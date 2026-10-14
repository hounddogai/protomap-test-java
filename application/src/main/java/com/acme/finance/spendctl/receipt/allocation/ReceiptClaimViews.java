package com.acme.finance.spendctl.receipt.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptClaimViews {
    private ReceiptClaimViews() {}

    public static ReceiptClaimView toReceiptClaimView(ReceiptClaim item) {
        return new ReceiptClaimView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getDescription(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptClaimView> toReceiptClaimViews(List<ReceiptClaim> items) {
        List<ReceiptClaimView> views = new ArrayList<>();
        for (ReceiptClaim item : items) {
            views.add(toReceiptClaimView(item));
        }
        return views;
    }

    public static double sumReceiptClaimView(ReceiptClaimView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedScore = Double.parseDouble(view.score());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedBatchSize + parsedScore + (double) parsedExpiresAt;
    }
}
