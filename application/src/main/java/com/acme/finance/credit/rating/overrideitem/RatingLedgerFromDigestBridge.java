package com.acme.finance.credit.rating.overrideitem;

import com.acme.finance.credit.limitbreach.baseline.LimitBreachBaselinePolicies;
import com.acme.finance.credit.limitbreach.baseline.PendingLimitBreachDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingLedgerFromDigestBridge {
    private RatingLedgerFromDigestBridge() {}

    public static Map<String, Double> summarizePendingLimitBreachDigestsForLedger(List<PendingLimitBreachDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingLimitBreachDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RatingLedger> deriveRatingLedgersFromDigest(List<PendingLimitBreachDigest> items) {
        List<RatingLedger> out = new ArrayList<>();
        for (PendingLimitBreachDigest item : items) {
            RatingLedger derived = RatingLedgers.newRatingLedger(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceRatingLedger(RatingLedger item) {
        return LimitBreachBaselinePolicies.normalizeLimitBreachBaselineCode(item.getCode());
    }
}
