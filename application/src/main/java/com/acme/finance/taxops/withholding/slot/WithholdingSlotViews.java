package com.acme.finance.taxops.withholding.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingSlotViews {
    private WithholdingSlotViews() {}

    public static WithholdingSlotView toWithholdingSlotView(WithholdingSlot item) {
        return new WithholdingSlotView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getUnit(),
                item.getCountry(),
                Integer.toString(item.getUpdatedAt()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingSlotView> toWithholdingSlotViews(List<WithholdingSlot> items) {
        List<WithholdingSlotView> views = new ArrayList<>();
        for (WithholdingSlot item : items) {
            views.add(toWithholdingSlotView(item));
        }
        return views;
    }

    public static double sumWithholdingSlotView(WithholdingSlotView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return (double) parsedDurationMinutes + parsedBudget + (double) parsedUpdatedAt;
    }
}
