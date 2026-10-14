package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultStatutoryReturnSlotViews {
    private DefaultStatutoryReturnSlotViews() {}

    public static DefaultStatutoryReturnSlotView toDefaultStatutoryReturnSlotView(DefaultStatutoryReturnSlot item) {
        return new DefaultStatutoryReturnSlotView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultStatutoryReturnSlotView> toDefaultStatutoryReturnSlotViews(List<DefaultStatutoryReturnSlot> items) {
        List<DefaultStatutoryReturnSlotView> views = new ArrayList<>();
        for (DefaultStatutoryReturnSlot item : items) {
            views.add(toDefaultStatutoryReturnSlotView(item));
        }
        return views;
    }

    public static double sumDefaultStatutoryReturnSlotView(DefaultStatutoryReturnSlotView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedCeiling + (double) parsedAttempts + (double) parsedUpdatedAt;
    }
}
