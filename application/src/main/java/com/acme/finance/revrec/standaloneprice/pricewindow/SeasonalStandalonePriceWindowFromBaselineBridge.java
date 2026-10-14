package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.revrec.contract.baseline.AdaptiveContractSegmentPolicies;
import com.acme.finance.revrec.contract.baseline.ContractBaseline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalStandalonePriceWindowFromBaselineBridge {
    private SeasonalStandalonePriceWindowFromBaselineBridge() {}

    public static Map<String, Double> summarizeContractBaselinesForWindow(List<ContractBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalStandalonePriceWindow> deriveSeasonalStandalonePriceWindowsFromBaseline(List<ContractBaseline> items) {
        List<SeasonalStandalonePriceWindow> out = new ArrayList<>();
        for (ContractBaseline item : items) {
            SeasonalStandalonePriceWindow derived = SeasonalStandalonePriceWindows.newSeasonalStandalonePriceWindow(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double splitSeasonalStandalonePriceWindow(SeasonalStandalonePriceWindow item) {
        return AdaptiveContractSegmentPolicies.adaptiveContractSegmentWeight(3, true);
    }
}
