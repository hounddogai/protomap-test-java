package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentBundleViews {
    private CommitmentBundleViews() {}

    public static CommitmentBundleView toCommitmentBundleView(CommitmentBundle item) {
        return new CommitmentBundleView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                item.getLedgerCode(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getInvoiceRef(),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentBundleView> toCommitmentBundleViews(List<CommitmentBundle> items) {
        List<CommitmentBundleView> views = new ArrayList<>();
        for (CommitmentBundle item : items) {
            views.add(toCommitmentBundleView(item));
        }
        return views;
    }

    public static double sumCommitmentBundleView(CommitmentBundleView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedUpdatedAt + (double) parsedTenorDays + parsedAmount;
    }
}
