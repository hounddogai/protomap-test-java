package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantPlanViews {
    private CovenantPlanViews() {}

    public static CovenantPlanView toCovenantPlanView(CovenantPlan item) {
        return new CovenantPlanView(
                item.getCode(),
                item.getName(),
                item.getInvoiceRef(),
                item.getNotes(),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantPlanView> toCovenantPlanViews(List<CovenantPlan> items) {
        List<CovenantPlanView> views = new ArrayList<>();
        for (CovenantPlan item : items) {
            views.add(toCovenantPlanView(item));
        }
        return views;
    }

    public static double sumCovenantPlanView(CovenantPlanView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedCeiling;
    }
}
