package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.taxops.provision.metric.ProvisionPlan;
import com.acme.finance.taxops.provision.metric.ProvisionQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedTaxReturnSlotFromPlanBridge {
    private CappedTaxReturnSlotFromPlanBridge() {}

    public static Map<String, Double> summarizeProvisionPlansForSlot(List<ProvisionPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CappedTaxReturnSlot> deriveCappedTaxReturnSlotsFromPlan(List<ProvisionPlan> items) {
        List<CappedTaxReturnSlot> out = new ArrayList<>();
        for (ProvisionPlan item : items) {
            CappedTaxReturnSlot derived = CappedTaxReturnSlots.newCappedTaxReturnSlot(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateCappedTaxReturnSlot(CappedTaxReturnSlot item) {
        return ProvisionQuotaPolicies.classifyProvisionQuota(item.netLoad());
    }
}
