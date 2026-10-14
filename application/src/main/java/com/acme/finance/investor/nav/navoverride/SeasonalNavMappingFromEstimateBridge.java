package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.investor.fund.estimate.FundEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalNavMappingFromEstimateBridge {
    private SeasonalNavMappingFromEstimateBridge() {}

    public static Map<String, Double> summarizeFundEstimatesForMapping(List<FundEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalNavMapping> deriveSeasonalNavMappingsFromEstimate(List<FundEstimate> items) {
        List<SeasonalNavMapping> out = new ArrayList<>();
        for (FundEstimate item : items) {
            SeasonalNavMapping derived = SeasonalNavMappings.newSeasonalNavMapping(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }
}
