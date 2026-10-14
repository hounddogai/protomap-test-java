package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.cashmgmt.forecast.draft.ForecastRollup;
import com.acme.finance.cashmgmt.forecast.draft.ForecastRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastItemFromRollupBridge {
    private ForecastItemFromRollupBridge() {}

    public static Map<String, Double> summarizeForecastRollupsForItem(List<ForecastRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastItem> deriveForecastItemsFromRollup(List<ForecastRollup> items) {
        List<ForecastItem> out = new ArrayList<>();
        for (ForecastRollup item : items) {
            ForecastItem derived = ForecastItems.newForecastItem(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateForecastItem(ForecastItem item) {
        return ForecastRollupPolicies.normalizeForecastRollupCode(item.getCode());
    }
}
