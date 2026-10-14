package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.spendctl.purchasecard.profile.PurchaseCardLedgerPolicies;
import com.acme.finance.spendctl.purchasecard.profile.PurchaseCardProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitDigestFromProfileBridge {
    private SpendLimitDigestFromProfileBridge() {}

    public static Map<String, Double> summarizePurchaseCardProfilesForDigest(List<PurchaseCardProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitDigest> deriveSpendLimitDigestsFromProfile(List<PurchaseCardProfile> items) {
        List<SpendLimitDigest> out = new ArrayList<>();
        for (PurchaseCardProfile item : items) {
            SpendLimitDigest derived = SpendLimitDigests.newSpendLimitDigest(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateSpendLimitDigest(SpendLimitDigest item) {
        return PurchaseCardLedgerPolicies.classifyPurchaseCardLedger(item.weightedTotal());
    }
}
