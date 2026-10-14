package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentGroupViews {
    private CommitmentGroupViews() {}

    public static CommitmentGroupView toCommitmentGroupView(CommitmentGroup item) {
        return new CommitmentGroupView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getSegment(),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentGroupView> toCommitmentGroupViews(List<CommitmentGroup> items) {
        List<CommitmentGroupView> views = new ArrayList<>();
        for (CommitmentGroup item : items) {
            views.add(toCommitmentGroupView(item));
        }
        return views;
    }

    public static double sumCommitmentGroupView(CommitmentGroupView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedStartsAt + (double) parsedWindowDays + parsedTaxRate;
    }
}
