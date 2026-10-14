package com.acme.finance.investor.commitment.commitmenttarget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedCommitmentTargetViews {
    private BatchedCommitmentTargetViews() {}

    public static BatchedCommitmentTargetView toBatchedCommitmentTargetView(BatchedCommitmentTarget item) {
        return new BatchedCommitmentTargetView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getLocale(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedCommitmentTargetView> toBatchedCommitmentTargetViews(List<BatchedCommitmentTarget> items) {
        List<BatchedCommitmentTargetView> views = new ArrayList<>();
        for (BatchedCommitmentTarget item : items) {
            views.add(toBatchedCommitmentTargetView(item));
        }
        return views;
    }

    public static double sumBatchedCommitmentTargetView(BatchedCommitmentTargetView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedCeiling + (double) parsedEndsAt;
    }
}
