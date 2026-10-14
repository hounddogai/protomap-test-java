package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.closeops.accrual.preference.RegionalAccrualMapping;
import com.acme.finance.closeops.accrual.preference.RegionalAccrualMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ConsolidationWindowFromMappingBridge {
    private ConsolidationWindowFromMappingBridge() {}

    public static Map<String, Double> summarizeRegionalAccrualMappingsForWindow(List<RegionalAccrualMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalAccrualMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ConsolidationWindow> deriveConsolidationWindowsFromMapping(List<RegionalAccrualMapping> items) {
        List<ConsolidationWindow> out = new ArrayList<>();
        for (RegionalAccrualMapping item : items) {
            ConsolidationWindow derived = ConsolidationWindows.newConsolidationWindow(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeConsolidationWindow(ConsolidationWindow item) {
        return RegionalAccrualMappingPolicies.regionalAccrualMappingBucket(item.netTotal());
    }
}
