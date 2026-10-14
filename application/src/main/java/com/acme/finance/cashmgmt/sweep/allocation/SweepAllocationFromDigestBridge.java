package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.cashmgmt.bankstatement.agreement.CappedBankStatementDigest;
import com.acme.finance.cashmgmt.bankstatement.agreement.ScheduledBankStatementAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepAllocationFromDigestBridge {
    private SweepAllocationFromDigestBridge() {}

    public static Map<String, Double> summarizeCappedBankStatementDigestsForAllocation(List<CappedBankStatementDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedBankStatementDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SweepAllocation> deriveSweepAllocationsFromDigest(List<CappedBankStatementDigest> items) {
        List<SweepAllocation> out = new ArrayList<>();
        for (CappedBankStatementDigest item : items) {
            SweepAllocation derived = SweepAllocations.newSweepAllocation(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifySweepAllocationExtra(SweepAllocation item) {
        return ScheduledBankStatementAgreementPolicies.normalizeScheduledBankStatementAgreementCode(item.getCode());
    }
}
