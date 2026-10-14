package com.acme.finance.investor.commitment.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentWindowViews {
    private CommitmentWindowViews() {}

    public static CommitmentWindowView toCommitmentWindowView(CommitmentWindow item) {
        return new CommitmentWindowView(
                item.getCode(),
                item.getName(),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.isPinned()),
                item.getFiscalPeriod(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentWindowView> toCommitmentWindowViews(List<CommitmentWindow> items) {
        List<CommitmentWindowView> views = new ArrayList<>();
        for (CommitmentWindow item : items) {
            views.add(toCommitmentWindowView(item));
        }
        return views;
    }

    public static double sumCommitmentWindowView(CommitmentWindowView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedRate + (double) parsedSequence;
    }
}
