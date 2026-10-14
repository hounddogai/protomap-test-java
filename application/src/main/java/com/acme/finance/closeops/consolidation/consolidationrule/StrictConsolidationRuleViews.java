package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictConsolidationRuleViews {
    private StrictConsolidationRuleViews() {}

    public static StrictConsolidationRuleView toStrictConsolidationRuleView(StrictConsolidationRule item) {
        return new StrictConsolidationRuleView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictConsolidationRuleView> toStrictConsolidationRuleViews(List<StrictConsolidationRule> items) {
        List<StrictConsolidationRuleView> views = new ArrayList<>();
        for (StrictConsolidationRule item : items) {
            views.add(toStrictConsolidationRuleView(item));
        }
        return views;
    }

    public static double sumStrictConsolidationRuleView(StrictConsolidationRuleView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return (double) parsedValueDate + (double) parsedAttempts;
    }
}
