package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.leasing.renewal.claim.RenewalClaim;
import com.acme.finance.leasing.renewal.claim.RenewalClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RightOfUseAssignmentFromClaimBridge {
    private RightOfUseAssignmentFromClaimBridge() {}

    public static Map<String, Double> summarizeRenewalClaimsForAssignment(List<RenewalClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RenewalClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RightOfUseAssignment> deriveRightOfUseAssignmentsFromClaim(List<RenewalClaim> items) {
        List<RightOfUseAssignment> out = new ArrayList<>();
        for (RenewalClaim item : items) {
            RightOfUseAssignment derived = RightOfUseAssignments.newRightOfUseAssignment(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateRightOfUseAssignment(RightOfUseAssignment item) {
        return RenewalClaimPolicies.renewalClaimBucket(item.effectiveExposure());
    }
}
