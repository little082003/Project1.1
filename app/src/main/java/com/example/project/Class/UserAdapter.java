package com.example.project.Class;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.example.project.Class.UserEntity;
import com.example.project.R;

import java.util.ArrayList;
import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {
    public interface OnUserLongClickListener {
        void onLongClick(UserEntity user);
    }

    private final List<UserEntity> users = new ArrayList<>();
    @Nullable
    private OnUserLongClickListener longClickListener;
    @Nullable
    private String loggedInEmail;

    public void submitList(@Nullable List<UserEntity> newUsers) {
        users.clear();
        if (newUsers != null) {
            users.addAll(newUsers);
        }
        notifyDataSetChanged();
    }

    public void setOnUserLongClickListener(@Nullable OnUserLongClickListener listener) {
        this.longClickListener = listener;
    }

    public void setLoggedInEmail(@Nullable String email) {
        this.loggedInEmail = email;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        UserEntity user = users.get(position);
        holder.bind(user, loggedInEmail);
        holder.itemView.setOnLongClickListener(v -> {
            if (longClickListener != null) {
                longClickListener.onLongClick(user);
                return true;
            }
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    static class UserViewHolder extends RecyclerView.ViewHolder {

        private final TextView txtName;
        private final TextView txtEmail;

        UserViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtItemName);
            txtEmail = itemView.findViewById(R.id.txtItemEmail);
        }

        void bind(UserEntity user, @Nullable String loggedEmail) {
            String displayName = user.username != null ? user.username : "";
            if (loggedEmail != null && loggedEmail.equals(user.email)) {
                displayName = itemView.getContext().getString(R.string.user_item_self, displayName);
            }
            txtName.setText(displayName);
            String emailText = user.email != null ? user.email : "";
            txtEmail.setText(emailText);
        }
    }
}


