package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.investor.fund.batch.FundPreference;
import com.acme.finance.investor.fund.batch.PendingFundAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingCommitmentWindowFromPreferenceBridge {
    private PendingCommitmentWindowFromPreferenceBridge() {}

    public static Map<String, Double> summarizeFundPreferencesForWindow(List<FundPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PendingCommitmentWindow> derivePendingCommitmentWindowsFromPreference(List<FundPreference> items) {
        List<PendingCommitmentWindow> out = new ArrayList<>();
        for (FundPreference item : items) {
            PendingCommitmentWindow derived = PendingCommitmentWindows.newPendingCommitmentWindow(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double estimatePendingCommitmentWindow(PendingCommitmentWindow item) {
        return PendingFundAssignmentPolicies.pendingFundAssignmentWeight(2, true);
    }
}
