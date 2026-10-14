package com.acme.finance.taxops.provision.request;

import com.acme.finance.taxops.taxreturn.recorditem.TaxReturnAllocation;
import com.acme.finance.taxops.taxreturn.recorditem.TaxReturnSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionRequestFromAllocationBridge {
    private ProvisionRequestFromAllocationBridge() {}

    public static Map<String, Double> summarizeTaxReturnAllocationsForRequest(List<TaxReturnAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionRequest> deriveProvisionRequestsFromAllocation(List<TaxReturnAllocation> items) {
        List<ProvisionRequest> out = new ArrayList<>();
        for (TaxReturnAllocation item : items) {
            ProvisionRequest derived = ProvisionRequests.newProvisionRequest(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyProvisionRequest(ProvisionRequest item) {
        return TaxReturnSegmentPolicies.normalizeTaxReturnSegmentCode(item.getCode());
    }
}
