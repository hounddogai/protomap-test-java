package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanVarianceViews {
    private HeadcountPlanVarianceViews() {}

    public static HeadcountPlanVarianceView toHeadcountPlanVarianceView(HeadcountPlanVariance item) {
        return new HeadcountPlanVarianceView(
                item.getCode(),
                item.getLabel(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanVarianceView> toHeadcountPlanVarianceViews(List<HeadcountPlanVariance> items) {
        List<HeadcountPlanVarianceView> views = new ArrayList<>();
        for (HeadcountPlanVariance item : items) {
            views.add(toHeadcountPlanVarianceView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanVarianceView(HeadcountPlanVarianceView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return parsedBudget + (double) parsedRetries;
    }
}
