package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingPlanVersionBudgetViews {
    private PendingPlanVersionBudgetViews() {}

    public static PendingPlanVersionBudgetView toPendingPlanVersionBudgetView(PendingPlanVersionBudget item) {
        return new PendingPlanVersionBudgetView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                item.getCategory(),
                Integer.toString(item.getCapacity()),
                item.getLabel(),
                Text.truncate(item.getCurrency(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getDescription(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getChecksum(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingPlanVersionBudgetView> toPendingPlanVersionBudgetViews(List<PendingPlanVersionBudget> items) {
        List<PendingPlanVersionBudgetView> views = new ArrayList<>();
        for (PendingPlanVersionBudget item : items) {
            views.add(toPendingPlanVersionBudgetView(item));
        }
        return views;
    }

    public static double sumPendingPlanVersionBudgetView(PendingPlanVersionBudgetView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedCapacity + parsedMaximum + (double) parsedWindowDays;
    }
}
