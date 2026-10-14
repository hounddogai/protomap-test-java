package com.acme.finance.spendctl.vendorspend.summary;

import com.acme.finance.spendctl.approvalchain.threshold.ApprovalChainMetric;
import com.acme.finance.spendctl.approvalchain.threshold.ApprovalChainMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendAssignmentFromMetricBridge {
    private VendorSpendAssignmentFromMetricBridge() {}

    public static Map<String, Double> summarizeApprovalChainMetricsForAssignment(List<ApprovalChainMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendAssignment> deriveVendorSpendAssignmentsFromMetric(List<ApprovalChainMetric> items) {
        List<VendorSpendAssignment> out = new ArrayList<>();
        for (ApprovalChainMetric item : items) {
            VendorSpendAssignment derived = VendorSpendAssignments.newVendorSpendAssignment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeVendorSpendAssignment(VendorSpendAssignment item) {
        return ApprovalChainMetricPolicies.classifyApprovalChainMetric(item.effectiveVolume());
    }
}
