package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.taxops.taxlot.allocation.TaxLotSummary;
import com.acme.finance.taxops.taxlot.allocation.TaxLotSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionRuleFromSummaryBridge {
    private ProvisionRuleFromSummaryBridge() {}

    public static Map<String, Double> summarizeTaxLotSummariesForRule(List<TaxLotSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionRule> deriveProvisionRulesFromSummary(List<TaxLotSummary> items) {
        List<ProvisionRule> out = new ArrayList<>();
        for (TaxLotSummary item : items) {
            ProvisionRule derived = ProvisionRules.newProvisionRule(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateProvisionRule(ProvisionRule item) {
        return TaxLotSummaryPolicies.taxLotSummaryBucket(item.measuredValue());
    }
}
