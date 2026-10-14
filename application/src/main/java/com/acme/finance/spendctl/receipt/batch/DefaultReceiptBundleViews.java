package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultReceiptBundleViews {
    private DefaultReceiptBundleViews() {}

    public static DefaultReceiptBundleView toDefaultReceiptBundleView(DefaultReceiptBundle item) {
        return new DefaultReceiptBundleView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getCurrency(), 80),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultReceiptBundleView> toDefaultReceiptBundleViews(List<DefaultReceiptBundle> items) {
        List<DefaultReceiptBundleView> views = new ArrayList<>();
        for (DefaultReceiptBundle item : items) {
            views.add(toDefaultReceiptBundleView(item));
        }
        return views;
    }

    public static double sumDefaultReceiptBundleView(DefaultReceiptBundleView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedRevision = Integer.parseInt(view.revisionText());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedAttempts + (double) parsedRevision + parsedBudget;
    }
}
