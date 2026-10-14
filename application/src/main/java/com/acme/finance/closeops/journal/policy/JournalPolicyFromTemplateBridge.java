package com.acme.finance.closeops.journal.policy;

import com.acme.finance.closeops.periodclose.rollup.PeriodCloseTemplate;
import com.acme.finance.closeops.periodclose.rollup.PeriodCloseTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalPolicyFromTemplateBridge {
    private JournalPolicyFromTemplateBridge() {}

    public static Map<String, Double> summarizePeriodCloseTemplatesForPolicy(List<PeriodCloseTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<JournalPolicy> deriveJournalPoliciesFromTemplate(List<PeriodCloseTemplate> items) {
        List<JournalPolicy> out = new ArrayList<>();
        for (PeriodCloseTemplate item : items) {
            JournalPolicy derived = JournalPolicies.newJournalPolicy(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankJournalPolicy(JournalPolicy item) {
        return PeriodCloseTemplatePolicies.periodCloseTemplateBucket(item.netExposure());
    }
}
