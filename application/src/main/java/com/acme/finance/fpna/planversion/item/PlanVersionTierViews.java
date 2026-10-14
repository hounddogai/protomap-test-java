package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionTierViews {
    private PlanVersionTierViews() {}

    public static PlanVersionTierView toPlanVersionTierView(PlanVersionTier item) {
        return new PlanVersionTierView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getVersion()),
                item.getRegion(),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionTierView> toPlanVersionTierViews(List<PlanVersionTier> items) {
        List<PlanVersionTierView> views = new ArrayList<>();
        for (PlanVersionTier item : items) {
            views.add(toPlanVersionTierView(item));
        }
        return views;
    }

    public static double sumPlanVersionTierView(PlanVersionTierView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedWindowDays + parsedMinimum + parsedPrincipal;
    }
}
