package com.acme.finance.taxops.filing.variance;

import com.acme.finance.taxops.taxlot.batch.TaxLotRule;
import com.acme.finance.taxops.taxlot.batch.TaxLotRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingFilingVarianceFromRuleBridge {
    private RollingFilingVarianceFromRuleBridge() {}

    public static Map<String, Double> summarizeTaxLotRulesForVariance(List<TaxLotRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RollingFilingVariance> deriveRollingFilingVariancesFromRule(List<TaxLotRule> items) {
        List<RollingFilingVariance> out = new ArrayList<>();
        for (TaxLotRule item : items) {
            RollingFilingVariance derived = RollingFilingVariances.newRollingFilingVariance(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleRollingFilingVariance(RollingFilingVariance item) {
        return TaxLotRulePolicies.taxLotRuleWeight(2, true);
    }
}
