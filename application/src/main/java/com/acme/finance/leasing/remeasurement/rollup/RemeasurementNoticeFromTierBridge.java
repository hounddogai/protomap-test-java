package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.leasing.rightofuse.tier.RightOfUseOverridePolicies;
import com.acme.finance.leasing.rightofuse.tier.RightOfUseTier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementNoticeFromTierBridge {
    private RemeasurementNoticeFromTierBridge() {}

    public static Map<String, Double> summarizeRightOfUseTiersForNotice(List<RightOfUseTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementNotice> deriveRemeasurementNoticesFromTier(List<RightOfUseTier> items) {
        List<RemeasurementNotice> out = new ArrayList<>();
        for (RightOfUseTier item : items) {
            RemeasurementNotice derived = RemeasurementNotices.newRemeasurementNotice(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignRemeasurementNotice(RemeasurementNotice item) {
        return RightOfUseOverridePolicies.normalizeRightOfUseOverrideCode(item.getCode());
    }
}
