package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.fpna.headcountplan.target.HeadcountPlanRollup;
import com.acme.finance.fpna.headcountplan.target.HeadcountPlanTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceItemFromRollupBridge {
    private VarianceItemFromRollupBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanRollupsForItem(List<HeadcountPlanRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceItem> deriveVarianceItemsFromRollup(List<HeadcountPlanRollup> items) {
        List<VarianceItem> out = new ArrayList<>();
        for (HeadcountPlanRollup item : items) {
            VarianceItem derived = VarianceItems.newVarianceItem(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeVarianceItem(VarianceItem item) {
        return HeadcountPlanTargetPolicies.normalizeHeadcountPlanTargetCode(item.getCode());
    }
}
