package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.taxops.provision.threshold.ProvisionMetricPolicies;
import com.acme.finance.taxops.provision.threshold.ProvisionThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingProfileFromThresholdBridge {
    private WithholdingProfileFromThresholdBridge() {}

    public static Map<String, Double> summarizeProvisionThresholdsForProfile(List<ProvisionThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingProfile> deriveWithholdingProfilesFromThreshold(List<ProvisionThreshold> items) {
        List<WithholdingProfile> out = new ArrayList<>();
        for (ProvisionThreshold item : items) {
            WithholdingProfile derived = WithholdingProfiles.newWithholdingProfile(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleWithholdingProfile(WithholdingProfile item) {
        return ProvisionMetricPolicies.normalizeProvisionMetricCode(item.getCode());
    }
}
