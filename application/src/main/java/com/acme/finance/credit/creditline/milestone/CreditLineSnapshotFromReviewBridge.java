package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.credit.collateral.agreement.CollateralPlanPolicies;
import com.acme.finance.credit.collateral.agreement.CollateralReview;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineSnapshotFromReviewBridge {
    private CreditLineSnapshotFromReviewBridge() {}

    public static Map<String, Double> summarizeCollateralReviewsForSnapshot(List<CollateralReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineSnapshot> deriveCreditLineSnapshotsFromReview(List<CollateralReview> items) {
        List<CreditLineSnapshot> out = new ArrayList<>();
        for (CollateralReview item : items) {
            CreditLineSnapshot derived = CreditLineSnapshots.newCreditLineSnapshot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileCreditLineSnapshot(CreditLineSnapshot item) {
        return CollateralPlanPolicies.normalizeCollateralPlanCode(item.getCode());
    }
}
