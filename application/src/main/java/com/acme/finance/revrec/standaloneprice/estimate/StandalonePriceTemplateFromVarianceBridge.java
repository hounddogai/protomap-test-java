package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.revrec.schedule.rollup.AdaptiveScheduleVariance;
import com.acme.finance.revrec.schedule.rollup.GlobalScheduleNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePriceTemplateFromVarianceBridge {
    private StandalonePriceTemplateFromVarianceBridge() {}

    public static Map<String, Double> summarizeAdaptiveScheduleVariancesForTemplate(List<AdaptiveScheduleVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveScheduleVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePriceTemplate> deriveStandalonePriceTemplatesFromVariance(List<AdaptiveScheduleVariance> items) {
        List<StandalonePriceTemplate> out = new ArrayList<>();
        for (AdaptiveScheduleVariance item : items) {
            StandalonePriceTemplate derived = StandalonePriceTemplates.newStandalonePriceTemplate(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankStandalonePriceTemplate(StandalonePriceTemplate item) {
        return GlobalScheduleNoticePolicies.globalScheduleNoticeBucket(item.weightedVolume());
    }
}
