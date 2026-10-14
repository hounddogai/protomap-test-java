package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptProfileViews {
    private ReceiptProfileViews() {}

    public static ReceiptProfileView toReceiptProfileView(ReceiptProfile item) {
        return new ReceiptProfileView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getNotes(), 80),
                Text.truncate(item.getCountry(), 40),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getAttempts()),
                item.getTimezone(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptProfileView> toReceiptProfileViews(List<ReceiptProfile> items) {
        List<ReceiptProfileView> views = new ArrayList<>();
        for (ReceiptProfile item : items) {
            views.add(toReceiptProfileView(item));
        }
        return views;
    }

    public static double sumReceiptProfileView(ReceiptProfileView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return (double) parsedValueDate + parsedMinimum + (double) parsedAttempts;
    }
}
