package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.taxops.provision.summary.GlobalProvisionBaseline;
import com.acme.finance.taxops.provision.summary.LenientProvisionCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultTaxLotMappingFromBaselineBridge {
    private DefaultTaxLotMappingFromBaselineBridge() {}

    public static Map<String, Double> summarizeGlobalProvisionBaselinesForMapping(List<GlobalProvisionBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalProvisionBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultTaxLotMapping> deriveDefaultTaxLotMappingsFromBaseline(List<GlobalProvisionBaseline> items) {
        List<DefaultTaxLotMapping> out = new ArrayList<>();
        for (GlobalProvisionBaseline item : items) {
            DefaultTaxLotMapping derived = DefaultTaxLotMappings.newDefaultTaxLotMapping(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileDefaultTaxLotMapping(DefaultTaxLotMapping item) {
        return LenientProvisionCyclePolicies.lenientProvisionCycleWeight(5, true);
    }
}
