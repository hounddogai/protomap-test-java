package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.leasing.remeasurement.adjustment.PendingRemeasurementProposal;
import com.acme.finance.leasing.remeasurement.adjustment.PendingRemeasurementProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedAmortizationSummaryFromProposalBridge {
    private BatchedAmortizationSummaryFromProposalBridge() {}

    public static Map<String, Double> summarizePendingRemeasurementProposalsForSummary(List<PendingRemeasurementProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingRemeasurementProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedAmortizationSummary> deriveBatchedAmortizationSummariesFromProposal(List<PendingRemeasurementProposal> items) {
        List<BatchedAmortizationSummary> out = new ArrayList<>();
        for (PendingRemeasurementProposal item : items) {
            BatchedAmortizationSummary derived = BatchedAmortizationSummaries.newBatchedAmortizationSummary(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectBatchedAmortizationSummary(BatchedAmortizationSummary item) {
        return PendingRemeasurementProposalPolicies.normalizePendingRemeasurementProposalCode(item.getCode());
    }
}
