package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.credit.exposure.entry.AdaptiveExposureEntryPolicies;
import com.acme.finance.credit.exposure.entry.TieredExposureQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureProfileFromQuotaBridge {
    private ExposureProfileFromQuotaBridge() {}

    public static Map<String, Double> summarizeTieredExposureQuotasForProfile(List<TieredExposureQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredExposureQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureProfile> deriveExposureProfilesFromQuota(List<TieredExposureQuota> items) {
        List<ExposureProfile> out = new ArrayList<>();
        for (TieredExposureQuota item : items) {
            ExposureProfile derived = ExposureProfiles.newExposureProfile(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double assignExposureProfile(ExposureProfile item) {
        return AdaptiveExposureEntryPolicies.adaptiveExposureEntryWeight(2, true);
    }
}
