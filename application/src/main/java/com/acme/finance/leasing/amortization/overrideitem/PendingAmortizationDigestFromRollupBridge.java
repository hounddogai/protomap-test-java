package com.acme.finance.leasing.amortization.overrideitem;

import com.acme.finance.leasing.amortization.amortizationrule.AmortizationRollup;
import com.acme.finance.leasing.amortization.amortizationrule.RegionalAmortizationRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingAmortizationDigestFromRollupBridge {
    private PendingAmortizationDigestFromRollupBridge() {}

    public static Map<String, Double> summarizeAmortizationRollupsForDigest(List<AmortizationRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingAmortizationDigest> derivePendingAmortizationDigestsFromRollup(List<AmortizationRollup> items) {
        List<PendingAmortizationDigest> out = new ArrayList<>();
        for (AmortizationRollup item : items) {
            PendingAmortizationDigest derived = PendingAmortizationDigests.newPendingAmortizationDigest(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolvePendingAmortizationDigest(PendingAmortizationDigest item) {
        return RegionalAmortizationRulePolicies.regionalAmortizationRuleBucket(item.weightedValue());
    }
}
