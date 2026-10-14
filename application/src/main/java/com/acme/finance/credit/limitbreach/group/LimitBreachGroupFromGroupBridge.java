package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.credit.creditline.group.CreditLineGroup;
import com.acme.finance.credit.creditline.group.CreditLineVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachGroupFromGroupBridge {
    private LimitBreachGroupFromGroupBridge() {}

    public static Map<String, Double> summarizeCreditLineGroupsForGroup(List<CreditLineGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachGroup> deriveLimitBreachGroupsFromGroup(List<CreditLineGroup> items) {
        List<LimitBreachGroup> out = new ArrayList<>();
        for (CreditLineGroup item : items) {
            LimitBreachGroup derived = LimitBreachGroups.newLimitBreachGroup(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planLimitBreachGroup(LimitBreachGroup item) {
        return CreditLineVariancePolicies.classifyCreditLineVariance(item.adjustedTotal());
    }
}
