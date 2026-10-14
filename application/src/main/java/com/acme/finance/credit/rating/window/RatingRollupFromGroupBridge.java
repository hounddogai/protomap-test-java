package com.acme.finance.credit.rating.window;

import com.acme.finance.credit.limitbreach.group.LimitBreachAgreementPolicies;
import com.acme.finance.credit.limitbreach.group.LimitBreachGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingRollupFromGroupBridge {
    private RatingRollupFromGroupBridge() {}

    public static Map<String, Double> summarizeLimitBreachGroupsForRollup(List<LimitBreachGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RatingRollup> deriveRatingRollupsFromGroup(List<LimitBreachGroup> items) {
        List<RatingRollup> out = new ArrayList<>();
        for (LimitBreachGroup item : items) {
            RatingRollup derived = RatingRollups.newRatingRollup(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planRatingRollup(RatingRollup item) {
        return LimitBreachAgreementPolicies.classifyLimitBreachAgreement(item.adjustedLoad());
    }
}
