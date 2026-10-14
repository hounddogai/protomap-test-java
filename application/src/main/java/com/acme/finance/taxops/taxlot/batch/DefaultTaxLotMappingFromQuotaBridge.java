package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.taxops.nexus.budget.NexusBudgetPolicies;
import com.acme.finance.taxops.nexus.budget.NexusQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultTaxLotMappingFromQuotaBridge {
    private DefaultTaxLotMappingFromQuotaBridge() {}

    public static Map<String, Double> summarizeNexusQuotasForMapping(List<NexusQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultTaxLotMapping> deriveDefaultTaxLotMappingsFromQuota(List<NexusQuota> items) {
        List<DefaultTaxLotMapping> out = new ArrayList<>();
        for (NexusQuota item : items) {
            DefaultTaxLotMapping derived = DefaultTaxLotMappings.newDefaultTaxLotMapping(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateDefaultTaxLotMapping(DefaultTaxLotMapping item) {
        return NexusBudgetPolicies.nexusBudgetBucket(item.weightedTotal());
    }
}
