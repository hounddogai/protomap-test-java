package com.acme.finance.credit.creditline.quota;

import com.acme.finance.credit.collateral.target.PrimaryCollateralTarget;
import com.acme.finance.credit.collateral.target.PrimaryCollateralTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingCreditLineQuotaFromTargetBridge {
    private PendingCreditLineQuotaFromTargetBridge() {}

    public static Map<String, Double> summarizePrimaryCollateralTargetsForQuota(List<PrimaryCollateralTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryCollateralTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PendingCreditLineQuota> derivePendingCreditLineQuotasFromTarget(List<PrimaryCollateralTarget> items) {
        List<PendingCreditLineQuota> out = new ArrayList<>();
        for (PrimaryCollateralTarget item : items) {
            PendingCreditLineQuota derived = PendingCreditLineQuotas.newPendingCreditLineQuota(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectPendingCreditLineQuota(PendingCreditLineQuota item) {
        return PrimaryCollateralTargetPolicies.primaryCollateralTargetBucket(item.weightedExposure());
    }
}
