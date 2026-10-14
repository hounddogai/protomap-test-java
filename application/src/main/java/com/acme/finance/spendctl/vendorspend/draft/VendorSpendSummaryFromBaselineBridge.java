package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.spendctl.vendorspend.plan.LenientVendorSpendBaseline;
import com.acme.finance.spendctl.vendorspend.plan.VendorSpendPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendSummaryFromBaselineBridge {
    private VendorSpendSummaryFromBaselineBridge() {}

    public static Map<String, Double> summarizeLenientVendorSpendBaselinesForSummary(List<LenientVendorSpendBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientVendorSpendBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendSummary> deriveVendorSpendSummariesFromBaseline(List<LenientVendorSpendBaseline> items) {
        List<VendorSpendSummary> out = new ArrayList<>();
        for (LenientVendorSpendBaseline item : items) {
            VendorSpendSummary derived = VendorSpendSummaries.newVendorSpendSummary(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double classifyVendorSpendSummary(VendorSpendSummary item) {
        return VendorSpendPlanPolicies.vendorSpendPlanWeight(4, true);
    }
}
