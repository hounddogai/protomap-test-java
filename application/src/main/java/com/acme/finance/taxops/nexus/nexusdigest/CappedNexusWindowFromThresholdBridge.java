package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.taxops.taxlot.preference.PrimaryTaxLotThreshold;
import com.acme.finance.taxops.taxlot.preference.SeasonalTaxLotForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedNexusWindowFromThresholdBridge {
    private CappedNexusWindowFromThresholdBridge() {}

    public static Map<String, Double> summarizePrimaryTaxLotThresholdsForWindow(List<PrimaryTaxLotThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryTaxLotThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CappedNexusWindow> deriveCappedNexusWindowsFromThreshold(List<PrimaryTaxLotThreshold> items) {
        List<CappedNexusWindow> out = new ArrayList<>();
        for (PrimaryTaxLotThreshold item : items) {
            CappedNexusWindow derived = CappedNexusWindows.newCappedNexusWindow(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double projectCappedNexusWindow(CappedNexusWindow item) {
        return SeasonalTaxLotForecastPolicies.seasonalTaxLotForecastWeight(9, true);
    }
}
