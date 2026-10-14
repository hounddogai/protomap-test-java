package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.fpna.driver.window.DriverException;
import com.acme.finance.fpna.driver.window.ManualDriverMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientHeadcountPlanOverrideFromExceptionBridge {
    private LenientHeadcountPlanOverrideFromExceptionBridge() {}

    public static Map<String, Double> summarizeDriverExceptionsForOverride(List<DriverException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DriverException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientHeadcountPlanOverride> deriveLenientHeadcountPlanOverridesFromException(List<DriverException> items) {
        List<LenientHeadcountPlanOverride> out = new ArrayList<>();
        for (DriverException item : items) {
            LenientHeadcountPlanOverride derived = LenientHeadcountPlanOverrides.newLenientHeadcountPlanOverride(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitLenientHeadcountPlanOverride(LenientHeadcountPlanOverride item) {
        return ManualDriverMetricPolicies.normalizeManualDriverMetricCode(item.getCode());
    }
}
