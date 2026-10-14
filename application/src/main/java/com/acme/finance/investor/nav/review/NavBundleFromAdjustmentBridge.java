package com.acme.finance.investor.nav.review;

import com.acme.finance.investor.nav.budget.NavAdjustment;
import com.acme.finance.investor.nav.budget.NavAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavBundleFromAdjustmentBridge {
    private NavBundleFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeNavAdjustmentsForBundle(List<NavAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NavAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<NavBundle> deriveNavBundlesFromAdjustment(List<NavAdjustment> items) {
        List<NavBundle> out = new ArrayList<>();
        for (NavAdjustment item : items) {
            NavBundle derived = NavBundles.newNavBundle(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double scoreNavBundle(NavBundle item) {
        return NavAdjustmentPolicies.navAdjustmentWeight(4, true);
    }
}
