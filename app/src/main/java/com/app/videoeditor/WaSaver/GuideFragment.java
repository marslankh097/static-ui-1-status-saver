package com.app.videoeditor.WaSaver;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.app.videoeditor.R;
import com.bumptech.glide.Glide;

public class GuideFragment extends Fragment {
    ImageView help1, help2, help3;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View localView = inflater.inflate(R.layout.frag_wapp_guide, container, false);

        help1 = localView.findViewById(R.id.help1);
        help2 = localView.findViewById(R.id.help2);
        help3 = localView.findViewById(R.id.help3);

        Glide.with(getActivity())
                .load(ContextCompat.getDrawable(getActivity(), R.drawable.help_1))
                .into(help1);

        Glide.with(getActivity())
                .load(ContextCompat.getDrawable(getActivity(), R.drawable.help_2))
                .into(help2);

        Glide.with(getActivity())
                .load(ContextCompat.getDrawable(getActivity(), R.drawable.help_3))
                .into(help3);
        return localView;
    }
}
