package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.investor.commitment.recorditem.CommitmentProposalPolicies;
import com.acme.finance.investor.commitment.recorditem.CommitmentRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavOverrideFromRecordBridge {
    private NavOverrideFromRecordBridge() {}

    public static Map<String, Double> summarizeCommitmentRecordsForOverride(List<CommitmentRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<NavOverride> deriveNavOverridesFromRecord(List<CommitmentRecord> items) {
        List<NavOverride> out = new ArrayList<>();
        for (CommitmentRecord item : items) {
            NavOverride derived = NavOverrides.newNavOverride(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateNavOverride(NavOverride item) {
        return CommitmentProposalPolicies.normalizeCommitmentProposalCode(item.getCode());
    }
}
