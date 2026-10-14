package com.acme.finance.taxops.withholding.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedWithholdingSlotViews {
    private WeightedWithholdingSlotViews() {}

    public static WeightedWithholdingSlotView toWeightedWithholdingSlotView(WeightedWithholdingSlot item) {
        return new WeightedWithholdingSlotView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Text.truncate(item.getName(), 80),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getExpiresAt()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedWithholdingSlotView> toWeightedWithholdingSlotViews(List<WeightedWithholdingSlot> items) {
        List<WeightedWithholdingSlotView> views = new ArrayList<>();
        for (WeightedWithholdingSlot item : items) {
            views.add(toWeightedWithholdingSlotView(item));
        }
        return views;
    }

    public static double sumWeightedWithholdingSlotView(WeightedWithholdingSlotView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedExpiresAt;
    }
}
