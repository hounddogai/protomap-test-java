package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultCommitmentThresholdViews {
    private DefaultCommitmentThresholdViews() {}

    public static DefaultCommitmentThresholdView toDefaultCommitmentThresholdView(DefaultCommitmentThreshold item) {
        return new DefaultCommitmentThresholdView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getRevision()),
                String.valueOf(item.isApproved()),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultCommitmentThresholdView> toDefaultCommitmentThresholdViews(List<DefaultCommitmentThreshold> items) {
        List<DefaultCommitmentThresholdView> views = new ArrayList<>();
        for (DefaultCommitmentThreshold item : items) {
            views.add(toDefaultCommitmentThresholdView(item));
        }
        return views;
    }

    public static double sumDefaultCommitmentThresholdView(DefaultCommitmentThresholdView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedRevision;
    }
}
