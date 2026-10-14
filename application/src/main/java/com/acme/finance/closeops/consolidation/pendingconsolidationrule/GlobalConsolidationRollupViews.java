package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalConsolidationRollupViews {
    private GlobalConsolidationRollupViews() {}

    public static GlobalConsolidationRollupView toGlobalConsolidationRollupView(GlobalConsolidationRollup item) {
        return new GlobalConsolidationRollupView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getAttempts()),
                item.getNotes(),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getUnit(),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalConsolidationRollupView> toGlobalConsolidationRollupViews(List<GlobalConsolidationRollup> items) {
        List<GlobalConsolidationRollupView> views = new ArrayList<>();
        for (GlobalConsolidationRollup item : items) {
            views.add(toGlobalConsolidationRollupView(item));
        }
        return views;
    }

    public static double sumGlobalConsolidationRollupView(GlobalConsolidationRollupView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedAttempts + parsedApprovalLimit + (double) parsedLimit;
    }
}
