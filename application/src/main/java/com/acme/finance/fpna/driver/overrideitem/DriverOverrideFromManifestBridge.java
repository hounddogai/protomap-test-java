package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.fpna.headcountplan.manifest.HeadcountPlanManifest;
import com.acme.finance.fpna.headcountplan.manifest.HeadcountPlanManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverOverrideFromManifestBridge {
    private DriverOverrideFromManifestBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanManifestsForOverride(List<HeadcountPlanManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<DriverOverride> deriveDriverOverridesFromManifest(List<HeadcountPlanManifest> items) {
        List<DriverOverride> out = new ArrayList<>();
        for (HeadcountPlanManifest item : items) {
            DriverOverride derived = DriverOverrides.newDriverOverride(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignDriverOverride(DriverOverride item) {
        return HeadcountPlanManifestPolicies.normalizeHeadcountPlanManifestCode(item.getCode());
    }
}
