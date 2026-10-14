package com.acme.finance.taxops.withholding.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingPlanViews {
    private WithholdingPlanViews() {}

    public static WithholdingPlanView toWithholdingPlanView(WithholdingPlan item) {
        return new WithholdingPlanView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingPlanView> toWithholdingPlanViews(List<WithholdingPlan> items) {
        List<WithholdingPlanView> views = new ArrayList<>();
        for (WithholdingPlan item : items) {
            views.add(toWithholdingPlanView(item));
        }
        return views;
    }

    public static double sumWithholdingPlanView(WithholdingPlanView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedMargin;
    }
}
