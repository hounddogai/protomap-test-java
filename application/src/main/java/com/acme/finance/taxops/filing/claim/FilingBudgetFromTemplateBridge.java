package com.acme.finance.taxops.filing.claim;

import com.acme.finance.taxops.nexus.template.NexusMetricPolicies;
import com.acme.finance.taxops.nexus.template.PendingNexusTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingBudgetFromTemplateBridge {
    private FilingBudgetFromTemplateBridge() {}

    public static Map<String, Double> summarizePendingNexusTemplatesForBudget(List<PendingNexusTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingNexusTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FilingBudget> deriveFilingBudgetsFromTemplate(List<PendingNexusTemplate> items) {
        List<FilingBudget> out = new ArrayList<>();
        for (PendingNexusTemplate item : items) {
            FilingBudget derived = FilingBudgets.newFilingBudget(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeFilingBudget(FilingBudget item) {
        return NexusMetricPolicies.nexusMetricWeight(9, true);
    }
}
