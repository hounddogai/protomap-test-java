package com.acme.finance.investor.nav.proposal;

import com.acme.finance.investor.commitment.baseline.CommitmentAuditPolicies;
import com.acme.finance.investor.commitment.baseline.CommitmentPreference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavRecordFromPreferenceBridge {
    private NavRecordFromPreferenceBridge() {}

    public static Map<String, Double> summarizeCommitmentPreferencesForRecord(List<CommitmentPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<NavRecord> deriveNavRecordsFromPreference(List<CommitmentPreference> items) {
        List<NavRecord> out = new ArrayList<>();
        for (CommitmentPreference item : items) {
            NavRecord derived = NavRecords.newNavRecord(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankNavRecord(NavRecord item) {
        return CommitmentAuditPolicies.classifyCommitmentAudit(item.projectedTotal());
    }
}
