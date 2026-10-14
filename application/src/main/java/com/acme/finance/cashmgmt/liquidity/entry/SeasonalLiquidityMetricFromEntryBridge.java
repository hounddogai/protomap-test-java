package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.cashmgmt.bankstatement.manifest.RegionalBankStatementEntry;
import com.acme.finance.cashmgmt.bankstatement.manifest.RegionalBankStatementEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalLiquidityMetricFromEntryBridge {
    private SeasonalLiquidityMetricFromEntryBridge() {}

    public static Map<String, Double> summarizeRegionalBankStatementEntriesForMetric(List<RegionalBankStatementEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalBankStatementEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalLiquidityMetric> deriveSeasonalLiquidityMetricsFromEntry(List<RegionalBankStatementEntry> items) {
        List<SeasonalLiquidityMetric> out = new ArrayList<>();
        for (RegionalBankStatementEntry item : items) {
            SeasonalLiquidityMetric derived = SeasonalLiquidityMetrics.newSeasonalLiquidityMetric(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeSeasonalLiquidityMetric(SeasonalLiquidityMetric item) {
        return RegionalBankStatementEntryPolicies.normalizeRegionalBankStatementEntryCode(item.getCode());
    }
}
