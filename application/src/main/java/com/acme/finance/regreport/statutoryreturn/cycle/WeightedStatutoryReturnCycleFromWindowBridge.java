package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.regreport.filing.window.FilingForecastPolicies;
import com.acme.finance.regreport.filing.window.ManualFilingWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedStatutoryReturnCycleFromWindowBridge {
    private WeightedStatutoryReturnCycleFromWindowBridge() {}

    public static Map<String, Double> summarizeManualFilingWindowsForCycle(List<ManualFilingWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualFilingWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedStatutoryReturnCycle> deriveWeightedStatutoryReturnCyclesFromWindow(List<ManualFilingWindow> items) {
        List<WeightedStatutoryReturnCycle> out = new ArrayList<>();
        for (ManualFilingWindow item : items) {
            WeightedStatutoryReturnCycle derived = WeightedStatutoryReturnCycles.newWeightedStatutoryReturnCycle(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceWeightedStatutoryReturnCycle(WeightedStatutoryReturnCycle item) {
        return FilingForecastPolicies.classifyFilingForecast(item.weightedValue());
    }
}
