package com.acme.finance.fpna.variance.profile;

import com.acme.finance.fpna.driver.agreement.DriverClaimPolicies;
import com.acme.finance.fpna.driver.agreement.DriverMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyVarianceProfileFromMappingBridge {
    private LegacyVarianceProfileFromMappingBridge() {}

    public static Map<String, Double> summarizeDriverMappingsForProfile(List<DriverMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DriverMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyVarianceProfile> deriveLegacyVarianceProfilesFromMapping(List<DriverMapping> items) {
        List<LegacyVarianceProfile> out = new ArrayList<>();
        for (DriverMapping item : items) {
            LegacyVarianceProfile derived = LegacyVarianceProfiles.newLegacyVarianceProfile(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double mergeLegacyVarianceProfile(LegacyVarianceProfile item) {
        return DriverClaimPolicies.driverClaimWeight(4, true);
    }
}
