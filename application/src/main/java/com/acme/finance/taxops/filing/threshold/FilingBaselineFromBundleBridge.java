package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.taxops.nexus.nexusestimate.GlobalNexusLedgerPolicies;
import com.acme.finance.taxops.nexus.nexusestimate.NexusBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingBaselineFromBundleBridge {
    private FilingBaselineFromBundleBridge() {}

    public static Map<String, Double> summarizeNexusBundlesForBaseline(List<NexusBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FilingBaseline> deriveFilingBaselinesFromBundle(List<NexusBundle> items) {
        List<FilingBaseline> out = new ArrayList<>();
        for (NexusBundle item : items) {
            FilingBaseline derived = FilingBaselines.newFilingBaseline(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyFilingBaselineExtra(FilingBaseline item) {
        return GlobalNexusLedgerPolicies.normalizeGlobalNexusLedgerCode(item.getCode());
    }
}
