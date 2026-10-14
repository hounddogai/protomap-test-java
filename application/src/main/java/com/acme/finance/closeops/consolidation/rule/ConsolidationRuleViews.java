package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationRuleViews {
    private ConsolidationRuleViews() {}

    public static ConsolidationRuleView toConsolidationRuleView(ConsolidationRule item) {
        return new ConsolidationRuleView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationRuleView> toConsolidationRuleViews(List<ConsolidationRule> items) {
        List<ConsolidationRuleView> views = new ArrayList<>();
        for (ConsolidationRule item : items) {
            views.add(toConsolidationRuleView(item));
        }
        return views;
    }

    public static double sumConsolidationRuleView(ConsolidationRuleView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedPriority + parsedPrincipal + parsedBudget;
    }
}
