package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.spendctl.receipt.allocation.ReceiptScore;
import com.acme.finance.spendctl.receipt.allocation.ReceiptScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitProfileFromScoreBridge {
    private SpendLimitProfileFromScoreBridge() {}

    public static Map<String, Double> summarizeReceiptScoresForProfile(List<ReceiptScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitProfile> deriveSpendLimitProfilesFromScore(List<ReceiptScore> items) {
        List<SpendLimitProfile> out = new ArrayList<>();
        for (ReceiptScore item : items) {
            SpendLimitProfile derived = SpendLimitProfiles.newSpendLimitProfile(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveSpendLimitProfile(SpendLimitProfile item) {
        return ReceiptScorePolicies.receiptScoreWeight(7, true);
    }
}
