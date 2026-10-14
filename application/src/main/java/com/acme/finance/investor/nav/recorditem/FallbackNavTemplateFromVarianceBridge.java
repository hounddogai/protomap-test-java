package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.investor.fund.tier.GlobalFundVariance;
import com.acme.finance.investor.fund.tier.SeasonalFundRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackNavTemplateFromVarianceBridge {
    private FallbackNavTemplateFromVarianceBridge() {}

    public static Map<String, Double> summarizeGlobalFundVariancesForTemplate(List<GlobalFundVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalFundVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackNavTemplate> deriveFallbackNavTemplatesFromVariance(List<GlobalFundVariance> items) {
        List<FallbackNavTemplate> out = new ArrayList<>();
        for (GlobalFundVariance item : items) {
            FallbackNavTemplate derived = FallbackNavTemplates.newFallbackNavTemplate(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double splitFallbackNavTemplate(FallbackNavTemplate item) {
        return SeasonalFundRecordPolicies.seasonalFundRecordWeight(7, true);
    }
}
