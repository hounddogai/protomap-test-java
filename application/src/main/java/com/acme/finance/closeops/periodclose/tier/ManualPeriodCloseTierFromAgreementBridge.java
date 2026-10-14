package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.closeops.consolidation.agreement.GlobalConsolidationClaimPolicies;
import com.acme.finance.closeops.consolidation.agreement.PendingConsolidationAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualPeriodCloseTierFromAgreementBridge {
    private ManualPeriodCloseTierFromAgreementBridge() {}

    public static Map<String, Double> summarizePendingConsolidationAgreementsForTier(List<PendingConsolidationAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingConsolidationAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ManualPeriodCloseTier> deriveManualPeriodCloseTiersFromAgreement(List<PendingConsolidationAgreement> items) {
        List<ManualPeriodCloseTier> out = new ArrayList<>();
        for (PendingConsolidationAgreement item : items) {
            ManualPeriodCloseTier derived = ManualPeriodCloseTiers.newManualPeriodCloseTier(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreManualPeriodCloseTier(ManualPeriodCloseTier item) {
        return GlobalConsolidationClaimPolicies.globalConsolidationClaimBucket(item.projectedLoad());
    }
}
