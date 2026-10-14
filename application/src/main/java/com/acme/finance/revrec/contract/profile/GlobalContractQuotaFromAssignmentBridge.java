package com.acme.finance.revrec.contract.profile;

import com.acme.finance.revrec.deferral.deferralestimate.AdaptiveDeferralEstimatePolicies;
import com.acme.finance.revrec.deferral.deferralestimate.DeferralAssignment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalContractQuotaFromAssignmentBridge {
    private GlobalContractQuotaFromAssignmentBridge() {}

    public static Map<String, Double> summarizeDeferralAssignmentsForQuota(List<DeferralAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalContractQuota> deriveGlobalContractQuotasFromAssignment(List<DeferralAssignment> items) {
        List<GlobalContractQuota> out = new ArrayList<>();
        for (DeferralAssignment item : items) {
            GlobalContractQuota derived = GlobalContractQuotas.newGlobalContractQuota(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreGlobalContractQuota(GlobalContractQuota item) {
        return AdaptiveDeferralEstimatePolicies.classifyAdaptiveDeferralEstimate(item.projectedExposure());
    }
}
