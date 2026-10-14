package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.spendctl.approvalchain.quota.GlobalApprovalChainAllocation;
import com.acme.finance.spendctl.approvalchain.quota.GlobalApprovalChainAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendForecastFromAllocationBridge {
    private VendorSpendForecastFromAllocationBridge() {}

    public static Map<String, Double> summarizeGlobalApprovalChainAllocationsForForecast(List<GlobalApprovalChainAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalApprovalChainAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendForecast> deriveVendorSpendForecastsFromAllocation(List<GlobalApprovalChainAllocation> items) {
        List<VendorSpendForecast> out = new ArrayList<>();
        for (GlobalApprovalChainAllocation item : items) {
            VendorSpendForecast derived = VendorSpendForecasts.newVendorSpendForecast(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileVendorSpendForecast(VendorSpendForecast item) {
        return GlobalApprovalChainAllocationPolicies.globalApprovalChainAllocationBucket(item.measuredValue());
    }
}
