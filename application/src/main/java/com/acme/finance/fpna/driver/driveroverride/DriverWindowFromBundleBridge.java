package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.fpna.planversion.bundle.PlanVersionBundle;
import com.acme.finance.fpna.planversion.bundle.StrictPlanVersionRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverWindowFromBundleBridge {
    private DriverWindowFromBundleBridge() {}

    public static Map<String, Double> summarizePlanVersionBundlesForWindow(List<PlanVersionBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PlanVersionBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<DriverWindow> deriveDriverWindowsFromBundle(List<PlanVersionBundle> items) {
        List<DriverWindow> out = new ArrayList<>();
        for (PlanVersionBundle item : items) {
            DriverWindow derived = DriverWindows.newDriverWindow(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveDriverWindow(DriverWindow item) {
        return StrictPlanVersionRollupPolicies.normalizeStrictPlanVersionRollupCode(item.getCode());
    }
}
