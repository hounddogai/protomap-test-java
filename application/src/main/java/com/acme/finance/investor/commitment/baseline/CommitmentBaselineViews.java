package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentBaselineViews {
    private CommitmentBaselineViews() {}

    public static CommitmentBaselineView toCommitmentBaselineView(CommitmentBaseline item) {
        return new CommitmentBaselineView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getGlAccount(),
                Text.truncate(item.getDescription(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentBaselineView> toCommitmentBaselineViews(List<CommitmentBaseline> items) {
        List<CommitmentBaselineView> views = new ArrayList<>();
        for (CommitmentBaseline item : items) {
            views.add(toCommitmentBaselineView(item));
        }
        return views;
    }

    public static double sumCommitmentBaselineView(CommitmentBaselineView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return (double) parsedBatchSize + (double) parsedBookingDate + parsedBudget;
    }
}
