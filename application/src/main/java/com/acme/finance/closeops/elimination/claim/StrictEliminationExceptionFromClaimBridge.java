package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.closeops.consolidation.agreement.GlobalConsolidationClaim;
import com.acme.finance.closeops.consolidation.agreement.PendingConsolidationAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictEliminationExceptionFromClaimBridge {
    private StrictEliminationExceptionFromClaimBridge() {}

    public static Map<String, Double> summarizeGlobalConsolidationClaimsForException(List<GlobalConsolidationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalConsolidationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StrictEliminationException> deriveStrictEliminationExceptionsFromClaim(List<GlobalConsolidationClaim> items) {
        List<StrictEliminationException> out = new ArrayList<>();
        for (GlobalConsolidationClaim item : items) {
            StrictEliminationException derived = StrictEliminationExceptions.newStrictEliminationException(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchStrictEliminationException(StrictEliminationException item) {
        return PendingConsolidationAgreementPolicies.pendingConsolidationAgreementBucket(item.measuredValue());
    }
}
