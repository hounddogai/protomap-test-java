package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.revrec.standaloneprice.request.GlobalStandalonePriceVariance;
import com.acme.finance.revrec.standaloneprice.request.GlobalStandalonePriceVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingDeferralAuditFromVarianceBridge {
    private RollingDeferralAuditFromVarianceBridge() {}

    public static Map<String, Double> summarizeGlobalStandalonePriceVariancesForAudit(List<GlobalStandalonePriceVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalStandalonePriceVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RollingDeferralAudit> deriveRollingDeferralAuditsFromVariance(List<GlobalStandalonePriceVariance> items) {
        List<RollingDeferralAudit> out = new ArrayList<>();
        for (GlobalStandalonePriceVariance item : items) {
            RollingDeferralAudit derived = RollingDeferralAudits.newRollingDeferralAudit(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double resolveRollingDeferralAudit(RollingDeferralAudit item) {
        return GlobalStandalonePriceVariancePolicies.globalStandalonePriceVarianceWeight(5, true);
    }
}
