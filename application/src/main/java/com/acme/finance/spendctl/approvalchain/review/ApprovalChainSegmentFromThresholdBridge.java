package com.acme.finance.spendctl.approvalchain.review;

import com.acme.finance.spendctl.vendorspend.adjustment.VendorSpendThreshold;
import com.acme.finance.spendctl.vendorspend.adjustment.VendorSpendThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainSegmentFromThresholdBridge {
    private ApprovalChainSegmentFromThresholdBridge() {}

    public static Map<String, Double> summarizeVendorSpendThresholdsForSegment(List<VendorSpendThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainSegment> deriveApprovalChainSegmentsFromThreshold(List<VendorSpendThreshold> items) {
        List<ApprovalChainSegment> out = new ArrayList<>();
        for (VendorSpendThreshold item : items) {
            ApprovalChainSegment derived = ApprovalChainSegments.newApprovalChainSegment(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeApprovalChainSegment(ApprovalChainSegment item) {
        return VendorSpendThresholdPolicies.vendorSpendThresholdBucket(item.projectedVolume());
    }
}
