package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.regreport.statutoryreturn.group.StatutoryReturnAudit;
import com.acme.finance.regreport.statutoryreturn.group.StatutoryReturnGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionSnapshotFromAuditBridge {
    private SubmissionSnapshotFromAuditBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnAuditsForSnapshot(List<StatutoryReturnAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionSnapshot> deriveSubmissionSnapshotsFromAudit(List<StatutoryReturnAudit> items) {
        List<SubmissionSnapshot> out = new ArrayList<>();
        for (StatutoryReturnAudit item : items) {
            SubmissionSnapshot derived = SubmissionSnapshots.newSubmissionSnapshot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankSubmissionSnapshot(SubmissionSnapshot item) {
        return StatutoryReturnGroupPolicies.statutoryReturnGroupWeight(9, true);
    }
}
