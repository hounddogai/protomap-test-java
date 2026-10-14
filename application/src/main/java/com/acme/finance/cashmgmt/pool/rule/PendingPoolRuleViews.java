package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingPoolRuleViews {
    private PendingPoolRuleViews() {}

    public static PendingPoolRuleView toPendingPoolRuleView(PendingPoolRule item) {
        return new PendingPoolRuleView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 64),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getSummary(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingPoolRuleView> toPendingPoolRuleViews(List<PendingPoolRule> items) {
        List<PendingPoolRuleView> views = new ArrayList<>();
        for (PendingPoolRule item : items) {
            views.add(toPendingPoolRuleView(item));
        }
        return views;
    }

    public static double sumPendingPoolRuleView(PendingPoolRuleView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedFxRate + (double) parsedWindowDays + parsedBudget;
    }
}
