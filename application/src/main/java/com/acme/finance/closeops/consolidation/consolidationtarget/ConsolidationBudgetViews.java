package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationBudgetViews {
    private ConsolidationBudgetViews() {}

    public static ConsolidationBudgetView toConsolidationBudgetView(ConsolidationBudget item) {
        return new ConsolidationBudgetView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getRevision()),
                item.getCostCenter(),
                item.getContactEmail(),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationBudgetView> toConsolidationBudgetViews(List<ConsolidationBudget> items) {
        List<ConsolidationBudgetView> views = new ArrayList<>();
        for (ConsolidationBudget item : items) {
            views.add(toConsolidationBudgetView(item));
        }
        return views;
    }

    public static double sumConsolidationBudgetView(ConsolidationBudgetView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedRevision + (double) parsedLimit;
    }
}
