package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingCycleViews {
    private WithholdingCycleViews() {}

    public static WithholdingCycleView toWithholdingCycleView(WithholdingCycle item) {
        return new WithholdingCycleView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getQuantity()),
                item.getOwnerId(),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingCycleView> toWithholdingCycleViews(List<WithholdingCycle> items) {
        List<WithholdingCycleView> views = new ArrayList<>();
        for (WithholdingCycle item : items) {
            views.add(toWithholdingCycleView(item));
        }
        return views;
    }

    public static double sumWithholdingCycleView(WithholdingCycleView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedQuantity;
    }
}
