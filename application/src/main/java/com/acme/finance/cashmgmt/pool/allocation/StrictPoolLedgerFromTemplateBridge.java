package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.cashmgmt.sweep.forecast.SweepTemplate;
import com.acme.finance.cashmgmt.sweep.forecast.SweepTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictPoolLedgerFromTemplateBridge {
    private StrictPoolLedgerFromTemplateBridge() {}

    public static Map<String, Double> summarizeSweepTemplatesForLedger(List<SweepTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<StrictPoolLedger> deriveStrictPoolLedgersFromTemplate(List<SweepTemplate> items) {
        List<StrictPoolLedger> out = new ArrayList<>();
        for (SweepTemplate item : items) {
            StrictPoolLedger derived = StrictPoolLedgers.newStrictPoolLedger(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planStrictPoolLedger(StrictPoolLedger item) {
        return SweepTemplatePolicies.normalizeSweepTemplateCode(item.getCode());
    }
}
