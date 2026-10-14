package com.acme.finance.taxops.provision.metric;

import com.acme.finance.taxops.taxreturn.assignment.LegacyTaxReturnReview;
import com.acme.finance.taxops.taxreturn.assignment.TaxReturnAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionBaselineFromReviewBridge {
    private ProvisionBaselineFromReviewBridge() {}

    public static Map<String, Double> summarizeLegacyTaxReturnReviewsForBaseline(List<LegacyTaxReturnReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyTaxReturnReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionBaseline> deriveProvisionBaselinesFromReview(List<LegacyTaxReturnReview> items) {
        List<ProvisionBaseline> out = new ArrayList<>();
        for (LegacyTaxReturnReview item : items) {
            ProvisionBaseline derived = ProvisionBaselines.newProvisionBaseline(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double settleProvisionBaseline(ProvisionBaseline item) {
        return TaxReturnAssignmentPolicies.taxReturnAssignmentWeight(2, true);
    }
}
