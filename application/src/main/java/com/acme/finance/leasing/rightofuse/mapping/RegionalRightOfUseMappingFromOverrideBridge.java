package com.acme.finance.leasing.rightofuse.mapping;

import com.acme.finance.leasing.paymentschedule.draft.RollingPaymentScheduleOverride;
import com.acme.finance.leasing.paymentschedule.draft.RollingPaymentScheduleOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalRightOfUseMappingFromOverrideBridge {
    private RegionalRightOfUseMappingFromOverrideBridge() {}

    public static Map<String, Double> summarizeRollingPaymentScheduleOverridesForMapping(List<RollingPaymentScheduleOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingPaymentScheduleOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalRightOfUseMapping> deriveRegionalRightOfUseMappingsFromOverride(List<RollingPaymentScheduleOverride> items) {
        List<RegionalRightOfUseMapping> out = new ArrayList<>();
        for (RollingPaymentScheduleOverride item : items) {
            RegionalRightOfUseMapping derived = RegionalRightOfUseMappings.newRegionalRightOfUseMapping(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeRegionalRightOfUseMapping(RegionalRightOfUseMapping item) {
        return RollingPaymentScheduleOverridePolicies.rollingPaymentScheduleOverrideBucket(item.projectedLoad());
    }
}
