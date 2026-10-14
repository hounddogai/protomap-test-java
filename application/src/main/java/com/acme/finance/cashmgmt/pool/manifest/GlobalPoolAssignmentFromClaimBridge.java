package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.cashmgmt.bankstatement.audit.AdaptiveBankStatementClaim;
import com.acme.finance.cashmgmt.bankstatement.audit.BankStatementAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalPoolAssignmentFromClaimBridge {
    private GlobalPoolAssignmentFromClaimBridge() {}

    public static Map<String, Double> summarizeAdaptiveBankStatementClaimsForAssignment(List<AdaptiveBankStatementClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveBankStatementClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalPoolAssignment> deriveGlobalPoolAssignmentsFromClaim(List<AdaptiveBankStatementClaim> items) {
        List<GlobalPoolAssignment> out = new ArrayList<>();
        for (AdaptiveBankStatementClaim item : items) {
            GlobalPoolAssignment derived = GlobalPoolAssignments.newGlobalPoolAssignment(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeGlobalPoolAssignment(GlobalPoolAssignment item) {
        return BankStatementAuditPolicies.normalizeBankStatementAuditCode(item.getCode());
    }
}
