package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.credit.limitbreach.breachagreement.BatchedLimitBreachAdjustment;
import com.acme.finance.credit.limitbreach.breachagreement.ManualLimitBreachAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingLimitBreachDigestFromAdjustmentBridge {
    private PendingLimitBreachDigestFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeBatchedLimitBreachAdjustmentsForDigest(List<BatchedLimitBreachAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedLimitBreachAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PendingLimitBreachDigest> derivePendingLimitBreachDigestsFromAdjustment(List<BatchedLimitBreachAdjustment> items) {
        List<PendingLimitBreachDigest> out = new ArrayList<>();
        for (BatchedLimitBreachAdjustment item : items) {
            PendingLimitBreachDigest derived = PendingLimitBreachDigests.newPendingLimitBreachDigest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double allocatePendingLimitBreachDigest(PendingLimitBreachDigest item) {
        return ManualLimitBreachAgreementPolicies.manualLimitBreachAgreementWeight(7, true);
    }
}
