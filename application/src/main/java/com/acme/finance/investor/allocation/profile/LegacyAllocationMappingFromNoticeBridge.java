package com.acme.finance.investor.allocation.profile;

import com.acme.finance.investor.commitment.target.CommitmentNotice;
import com.acme.finance.investor.commitment.target.SeasonalCommitmentAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyAllocationMappingFromNoticeBridge {
    private LegacyAllocationMappingFromNoticeBridge() {}

    public static Map<String, Double> summarizeCommitmentNoticesForMapping(List<CommitmentNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyAllocationMapping> deriveLegacyAllocationMappingsFromNotice(List<CommitmentNotice> items) {
        List<LegacyAllocationMapping> out = new ArrayList<>();
        for (CommitmentNotice item : items) {
            LegacyAllocationMapping derived = LegacyAllocationMappings.newLegacyAllocationMapping(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveLegacyAllocationMapping(LegacyAllocationMapping item) {
        return SeasonalCommitmentAssignmentPolicies.seasonalCommitmentAssignmentBucket(item.weightedExposure());
    }
}
