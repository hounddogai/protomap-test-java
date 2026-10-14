package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.revrec.deferral.baseline.DeferralBaselinePolicies;
import com.acme.finance.revrec.deferral.baseline.RollingDeferralAudit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePriceBundleFromAuditBridge {
    private StandalonePriceBundleFromAuditBridge() {}

    public static Map<String, Double> summarizeRollingDeferralAuditsForBundle(List<RollingDeferralAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingDeferralAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePriceBundle> deriveStandalonePriceBundlesFromAudit(List<RollingDeferralAudit> items) {
        List<StandalonePriceBundle> out = new ArrayList<>();
        for (RollingDeferralAudit item : items) {
            StandalonePriceBundle derived = StandalonePriceBundles.newStandalonePriceBundle(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignStandalonePriceBundle(StandalonePriceBundle item) {
        return DeferralBaselinePolicies.normalizeDeferralBaselineCode(item.getCode());
    }
}
