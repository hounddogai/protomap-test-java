package com.acme.finance.closeops.accrual.accrualledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualPlanViews {
    private AccrualPlanViews() {}

    public static AccrualPlanView toAccrualPlanView(AccrualPlan item) {
        return new AccrualPlanView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getLocale(),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualPlanView> toAccrualPlanViews(List<AccrualPlan> items) {
        List<AccrualPlanView> views = new ArrayList<>();
        for (AccrualPlan item : items) {
            views.add(toAccrualPlanView(item));
        }
        return views;
    }

    public static double sumAccrualPlanView(AccrualPlanView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
