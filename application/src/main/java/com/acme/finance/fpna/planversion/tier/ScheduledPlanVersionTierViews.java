package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledPlanVersionTierViews {
    private ScheduledPlanVersionTierViews() {}

    public static ScheduledPlanVersionTierView toScheduledPlanVersionTierView(ScheduledPlanVersionTier item) {
        return new ScheduledPlanVersionTierView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getLedgerCode(), 40),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledPlanVersionTierView> toScheduledPlanVersionTierViews(List<ScheduledPlanVersionTier> items) {
        List<ScheduledPlanVersionTierView> views = new ArrayList<>();
        for (ScheduledPlanVersionTier item : items) {
            views.add(toScheduledPlanVersionTierView(item));
        }
        return views;
    }

    public static double sumScheduledPlanVersionTierView(ScheduledPlanVersionTierView view) {
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedRetries = Integer.parseInt(view.retriesText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedLimit + (double) parsedRetries + (double) parsedTenorDays;
    }
}
