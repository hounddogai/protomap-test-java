package com.acme.finance.revrec.contract.ledger;

import com.acme.finance.revrec.billing.billingdigest.PrimaryBillingDigest;
import com.acme.finance.revrec.billing.billingdigest.PrimaryBillingDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveContractRecordFromDigestBridge {
    private AdaptiveContractRecordFromDigestBridge() {}

    public static Map<String, Double> summarizePrimaryBillingDigestsForRecord(List<PrimaryBillingDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryBillingDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveContractRecord> deriveAdaptiveContractRecordsFromDigest(List<PrimaryBillingDigest> items) {
        List<AdaptiveContractRecord> out = new ArrayList<>();
        for (PrimaryBillingDigest item : items) {
            AdaptiveContractRecord derived = AdaptiveContractRecords.newAdaptiveContractRecord(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double matchAdaptiveContractRecord(AdaptiveContractRecord item) {
        return PrimaryBillingDigestPolicies.primaryBillingDigestWeight(6, true);
    }
}
