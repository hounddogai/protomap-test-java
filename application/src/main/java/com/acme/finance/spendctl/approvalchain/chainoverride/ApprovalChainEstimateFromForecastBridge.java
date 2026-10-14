package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.spendctl.vendorspend.bundle.FallbackVendorSpendForecast;
import com.acme.finance.spendctl.vendorspend.bundle.VendorSpendProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainEstimateFromForecastBridge {
    private ApprovalChainEstimateFromForecastBridge() {}

    public static Map<String, Double> summarizeFallbackVendorSpendForecastsForEstimate(List<FallbackVendorSpendForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackVendorSpendForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainEstimate> deriveApprovalChainEstimatesFromForecast(List<FallbackVendorSpendForecast> items) {
        List<ApprovalChainEstimate> out = new ArrayList<>();
        for (FallbackVendorSpendForecast item : items) {
            ApprovalChainEstimate derived = ApprovalChainEstimates.newApprovalChainEstimate(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileApprovalChainEstimate(ApprovalChainEstimate item) {
        return VendorSpendProfilePolicies.classifyVendorSpendProfile(item.adjustedVolume());
    }
}
