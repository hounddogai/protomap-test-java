package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.leasing.lease.leaserollup.LeaseCycle;
import com.acme.finance.leasing.lease.leaserollup.LeaseCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationMappingFromCycleBridge {
    private AmortizationMappingFromCycleBridge() {}

    public static Map<String, Double> summarizeLeaseCyclesForMapping(List<LeaseCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationMapping> deriveAmortizationMappingsFromCycle(List<LeaseCycle> items) {
        List<AmortizationMapping> out = new ArrayList<>();
        for (LeaseCycle item : items) {
            AmortizationMapping derived = AmortizationMappings.newAmortizationMapping(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeAmortizationMapping(AmortizationMapping item) {
        return LeaseCyclePolicies.classifyLeaseCycle(item.weightedVolume());
    }
}
