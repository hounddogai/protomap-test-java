package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.regreport.attestation.target.AttestationCycle;
import com.acme.finance.regreport.attestation.target.AttestationEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionRecordFromCycleBridge {
    private SubmissionRecordFromCycleBridge() {}

    public static Map<String, Double> summarizeAttestationCyclesForRecord(List<AttestationCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionRecord> deriveSubmissionRecordsFromCycle(List<AttestationCycle> items) {
        List<SubmissionRecord> out = new ArrayList<>();
        for (AttestationCycle item : items) {
            SubmissionRecord derived = SubmissionRecords.newSubmissionRecord(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeSubmissionRecord(SubmissionRecord item) {
        return AttestationEntryPolicies.classifyAttestationEntry(item.measuredValue());
    }
}
