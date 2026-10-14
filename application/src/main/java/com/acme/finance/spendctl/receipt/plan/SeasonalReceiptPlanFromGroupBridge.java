package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.spendctl.vendorspend.spendmilestone.DefaultVendorSpendGroup;
import com.acme.finance.spendctl.vendorspend.spendmilestone.VendorSpendBaselinePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalReceiptPlanFromGroupBridge {
    private SeasonalReceiptPlanFromGroupBridge() {}

    public static Map<String, Double> summarizeDefaultVendorSpendGroupsForPlan(List<DefaultVendorSpendGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultVendorSpendGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalReceiptPlan> deriveSeasonalReceiptPlansFromGroup(List<DefaultVendorSpendGroup> items) {
        List<SeasonalReceiptPlan> out = new ArrayList<>();
        for (DefaultVendorSpendGroup item : items) {
            SeasonalReceiptPlan derived = SeasonalReceiptPlans.newSeasonalReceiptPlan(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applySeasonalReceiptPlan(SeasonalReceiptPlan item) {
        return VendorSpendBaselinePolicies.classifyVendorSpendBaseline(item.netVolume());
    }
}
