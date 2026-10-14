package com.acme.finance.regreport.template.item;

import com.acme.finance.regreport.submission.adjustment.SubmissionBudget;
import com.acme.finance.regreport.submission.adjustment.SubmissionOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateItemFromBudgetBridge {
    private TemplateItemFromBudgetBridge() {}

    public static Map<String, Double> summarizeSubmissionBudgetsForItem(List<SubmissionBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateItem> deriveTemplateItemsFromBudget(List<SubmissionBudget> items) {
        List<TemplateItem> out = new ArrayList<>();
        for (SubmissionBudget item : items) {
            TemplateItem derived = TemplateItems.newTemplateItem(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignTemplateItem(TemplateItem item) {
        return SubmissionOverridePolicies.normalizeSubmissionOverrideCode(item.getCode());
    }
}
