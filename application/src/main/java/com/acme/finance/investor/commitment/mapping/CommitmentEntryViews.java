package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentEntryViews {
    private CommitmentEntryViews() {}

    public static CommitmentEntryView toCommitmentEntryView(CommitmentEntry item) {
        return new CommitmentEntryView(
                item.getCode(),
                item.getLabel(),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getNotes(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentEntryView> toCommitmentEntryViews(List<CommitmentEntry> items) {
        List<CommitmentEntryView> views = new ArrayList<>();
        for (CommitmentEntry item : items) {
            views.add(toCommitmentEntryView(item));
        }
        return views;
    }

    public static double sumCommitmentEntryView(CommitmentEntryView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedPrincipal + (double) parsedUpdatedAt;
    }
}
