package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.investor.commitment.target.CommitmentTargetPolicies;
import com.acme.finance.investor.commitment.target.SeasonalCommitmentAssignment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientCommitmentBundleFromAssignmentBridge {
    private LenientCommitmentBundleFromAssignmentBridge() {}

    public static Map<String, Double> summarizeSeasonalCommitmentAssignmentsForBundle(List<SeasonalCommitmentAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalCommitmentAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientCommitmentBundle> deriveLenientCommitmentBundlesFromAssignment(List<SeasonalCommitmentAssignment> items) {
        List<LenientCommitmentBundle> out = new ArrayList<>();
        for (SeasonalCommitmentAssignment item : items) {
            LenientCommitmentBundle derived = LenientCommitmentBundles.newLenientCommitmentBundle(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchLenientCommitmentBundle(LenientCommitmentBundle item) {
        return CommitmentTargetPolicies.normalizeCommitmentTargetCode(item.getCode());
    }
}
