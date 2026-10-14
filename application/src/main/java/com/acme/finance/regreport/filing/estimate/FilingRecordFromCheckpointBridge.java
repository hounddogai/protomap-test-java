package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.regreport.attestation.mapping.PendingAttestationCheckpoint;
import com.acme.finance.regreport.attestation.mapping.StrictAttestationDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingRecordFromCheckpointBridge {
    private FilingRecordFromCheckpointBridge() {}

    public static Map<String, Double> summarizePendingAttestationCheckpointsForRecord(List<PendingAttestationCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingAttestationCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FilingRecord> deriveFilingRecordsFromCheckpoint(List<PendingAttestationCheckpoint> items) {
        List<FilingRecord> out = new ArrayList<>();
        for (PendingAttestationCheckpoint item : items) {
            FilingRecord derived = FilingRecords.newFilingRecord(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double mergeFilingRecord(FilingRecord item) {
        return StrictAttestationDraftPolicies.strictAttestationDraftWeight(1, true);
    }
}
