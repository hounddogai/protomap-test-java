package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import com.acme.finance.spendctl.approvalchain.chainoverride.ApprovalChainEstimate;
import com.acme.finance.spendctl.approvalchain.chainoverride.BatchedApprovalChainOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptScheduleFromEstimateBridge {
    private ReceiptScheduleFromEstimateBridge() {}

    public static Map<String, Double> summarizeApprovalChainEstimatesForSchedule(List<ApprovalChainEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptSchedule> deriveReceiptSchedulesFromEstimate(List<ApprovalChainEstimate> items) {
        List<ReceiptSchedule> out = new ArrayList<>();
        for (ApprovalChainEstimate item : items) {
            ReceiptSchedule derived = ReceiptSchedules.newReceiptSchedule(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectReceiptSchedule(ReceiptSchedule item) {
        return BatchedApprovalChainOverridePolicies.classifyBatchedApprovalChainOverride(item.weightedLoad());
    }
}
