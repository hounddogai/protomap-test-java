package com.acme.finance.taxops.withholding.template;

import com.acme.finance.taxops.taxlot.preference.SeasonalTaxLotForecast;
import com.acme.finance.taxops.taxlot.preference.SeasonalTaxLotForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackWithholdingSlotFromForecastBridge {
    private FallbackWithholdingSlotFromForecastBridge() {}

    public static Map<String, Double> summarizeSeasonalTaxLotForecastsForSlot(List<SeasonalTaxLotForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalTaxLotForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackWithholdingSlot> deriveFallbackWithholdingSlotsFromForecast(List<SeasonalTaxLotForecast> items) {
        List<FallbackWithholdingSlot> out = new ArrayList<>();
        for (SeasonalTaxLotForecast item : items) {
            FallbackWithholdingSlot derived = FallbackWithholdingSlots.newFallbackWithholdingSlot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleFallbackWithholdingSlot(FallbackWithholdingSlot item) {
        return SeasonalTaxLotForecastPolicies.seasonalTaxLotForecastWeight(6, true);
    }
}
