package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentMilestoneViews {
    private CommitmentMilestoneViews() {}

    public static CommitmentMilestoneView toCommitmentMilestoneView(CommitmentMilestone item) {
        return new CommitmentMilestoneView(
                item.getCode(),
                item.getName(),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentMilestoneView> toCommitmentMilestoneViews(List<CommitmentMilestone> items) {
        List<CommitmentMilestoneView> views = new ArrayList<>();
        for (CommitmentMilestone item : items) {
            views.add(toCommitmentMilestoneView(item));
        }
        return views;
    }

    public static double sumCommitmentMilestoneView(CommitmentMilestoneView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedPrincipal + parsedAmount;
    }
}
