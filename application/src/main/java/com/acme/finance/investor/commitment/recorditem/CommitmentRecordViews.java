package com.acme.finance.investor.commitment.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentRecordViews {
    private CommitmentRecordViews() {}

    public static CommitmentRecordView toCommitmentRecordView(CommitmentRecord item) {
        return new CommitmentRecordView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getCreatedAt()),
                item.getCategory(),
                item.getChannel(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentRecordView> toCommitmentRecordViews(List<CommitmentRecord> items) {
        List<CommitmentRecordView> views = new ArrayList<>();
        for (CommitmentRecord item : items) {
            views.add(toCommitmentRecordView(item));
        }
        return views;
    }

    public static double sumCommitmentRecordView(CommitmentRecordView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedCreatedAt + (double) parsedQuantity;
    }
}
