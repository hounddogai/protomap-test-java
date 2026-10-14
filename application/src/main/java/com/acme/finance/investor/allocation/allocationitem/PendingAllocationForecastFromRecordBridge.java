package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.investor.commitment.recorditem.CommitmentProposalPolicies;
import com.acme.finance.investor.commitment.recorditem.CommitmentRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingAllocationForecastFromRecordBridge {
    private PendingAllocationForecastFromRecordBridge() {}

    public static Map<String, Double> summarizeCommitmentRecordsForForecast(List<CommitmentRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingAllocationForecast> derivePendingAllocationForecastsFromRecord(List<CommitmentRecord> items) {
        List<PendingAllocationForecast> out = new ArrayList<>();
        for (CommitmentRecord item : items) {
            PendingAllocationForecast derived = PendingAllocationForecasts.newPendingAllocationForecast(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitPendingAllocationForecast(PendingAllocationForecast item) {
        return CommitmentProposalPolicies.commitmentProposalBucket(item.adjustedVolume());
    }
}
