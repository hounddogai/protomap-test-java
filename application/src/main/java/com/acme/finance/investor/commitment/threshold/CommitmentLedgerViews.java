package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentLedgerViews {
    private CommitmentLedgerViews() {}

    public static CommitmentLedgerView toCommitmentLedgerView(CommitmentLedger item) {
        return new CommitmentLedgerView(
                item.getCode(),
                item.getTitle(),
                item.getName(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentLedgerView> toCommitmentLedgerViews(List<CommitmentLedger> items) {
        List<CommitmentLedgerView> views = new ArrayList<>();
        for (CommitmentLedger item : items) {
            views.add(toCommitmentLedgerView(item));
        }
        return views;
    }

    public static double sumCommitmentLedgerView(CommitmentLedgerView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedScore = Double.parseDouble(view.scoreText());
        return (double) parsedRevision + parsedScore;
    }
}
