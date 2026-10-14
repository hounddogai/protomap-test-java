package com.acme.finance.taxops.withholding.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientWithholdingPlanViews {
    private LenientWithholdingPlanViews() {}

    public static LenientWithholdingPlanView toLenientWithholdingPlanView(LenientWithholdingPlan item) {
        return new LenientWithholdingPlanView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getUnit(),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientWithholdingPlanView> toLenientWithholdingPlanViews(List<LenientWithholdingPlan> items) {
        List<LenientWithholdingPlanView> views = new ArrayList<>();
        for (LenientWithholdingPlan item : items) {
            views.add(toLenientWithholdingPlanView(item));
        }
        return views;
    }

    public static double sumLenientWithholdingPlanView(LenientWithholdingPlanView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return parsedDiscount + parsedFloorValue;
    }
}
