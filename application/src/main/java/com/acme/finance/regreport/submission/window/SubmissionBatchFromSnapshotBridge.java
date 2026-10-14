package com.acme.finance.regreport.submission.window;

import com.acme.finance.regreport.filing.checkpoint.FilingCheckpointPolicies;
import com.acme.finance.regreport.filing.checkpoint.FilingSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionBatchFromSnapshotBridge {
    private SubmissionBatchFromSnapshotBridge() {}

    public static Map<String, Double> summarizeFilingSnapshotsForBatch(List<FilingSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionBatch> deriveSubmissionBatchesFromSnapshot(List<FilingSnapshot> items) {
        List<SubmissionBatch> out = new ArrayList<>();
        for (FilingSnapshot item : items) {
            SubmissionBatch derived = SubmissionBatches.newSubmissionBatch(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double projectSubmissionBatch(SubmissionBatch item) {
        return FilingCheckpointPolicies.filingCheckpointWeight(1, true);
    }
}
