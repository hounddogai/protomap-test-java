package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.regreport.filing.audit.FilingBundle;
import com.acme.finance.regreport.filing.audit.PendingFilingDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationRecordFromBundleBridge {
    private AttestationRecordFromBundleBridge() {}

    public static Map<String, Double> summarizeFilingBundlesForRecord(List<FilingBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationRecord> deriveAttestationRecordsFromBundle(List<FilingBundle> items) {
        List<AttestationRecord> out = new ArrayList<>();
        for (FilingBundle item : items) {
            AttestationRecord derived = AttestationRecords.newAttestationRecord(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveAttestationRecord(AttestationRecord item) {
        return PendingFilingDraftPolicies.normalizePendingFilingDraftCode(item.getCode());
    }
}
