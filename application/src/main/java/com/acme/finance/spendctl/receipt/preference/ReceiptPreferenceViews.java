package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptPreferenceViews {
    private ReceiptPreferenceViews() {}

    public static ReceiptPreferenceView toReceiptPreferenceView(ReceiptPreference item) {
        return new ReceiptPreferenceView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getDescription(),
                item.getTimezone(),
                Text.truncate(item.getContactEmail(), 80),
                item.getEntityCode(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptPreferenceView> toReceiptPreferenceViews(List<ReceiptPreference> items) {
        List<ReceiptPreferenceView> views = new ArrayList<>();
        for (ReceiptPreference item : items) {
            views.add(toReceiptPreferenceView(item));
        }
        return views;
    }

    public static double sumReceiptPreferenceView(ReceiptPreferenceView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedDurationMinutes + (double) parsedCreatedAt + parsedCost;
    }
}
