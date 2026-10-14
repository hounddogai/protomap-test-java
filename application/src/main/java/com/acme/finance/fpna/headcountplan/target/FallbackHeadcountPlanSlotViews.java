package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackHeadcountPlanSlotViews {
    private FallbackHeadcountPlanSlotViews() {}

    public static FallbackHeadcountPlanSlotView toFallbackHeadcountPlanSlotView(FallbackHeadcountPlanSlot item) {
        return new FallbackHeadcountPlanSlotView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 40),
                item.getFiscalPeriod(),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getCostCenter(), 80),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackHeadcountPlanSlotView> toFallbackHeadcountPlanSlotViews(List<FallbackHeadcountPlanSlot> items) {
        List<FallbackHeadcountPlanSlotView> views = new ArrayList<>();
        for (FallbackHeadcountPlanSlot item : items) {
            views.add(toFallbackHeadcountPlanSlotView(item));
        }
        return views;
    }

    public static double sumFallbackHeadcountPlanSlotView(FallbackHeadcountPlanSlotView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
