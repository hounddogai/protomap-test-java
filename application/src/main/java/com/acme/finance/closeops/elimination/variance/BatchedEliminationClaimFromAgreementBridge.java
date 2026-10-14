package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.closeops.consolidation.request.ConsolidationExceptionPolicies;
import com.acme.finance.closeops.consolidation.request.PrimaryConsolidationAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedEliminationClaimFromAgreementBridge {
    private BatchedEliminationClaimFromAgreementBridge() {}

    public static Map<String, Double> summarizePrimaryConsolidationAgreementsForClaim(List<PrimaryConsolidationAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryConsolidationAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedEliminationClaim> deriveBatchedEliminationClaimsFromAgreement(List<PrimaryConsolidationAgreement> items) {
        List<BatchedEliminationClaim> out = new ArrayList<>();
        for (PrimaryConsolidationAgreement item : items) {
            BatchedEliminationClaim derived = BatchedEliminationClaims.newBatchedEliminationClaim(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleBatchedEliminationClaim(BatchedEliminationClaim item) {
        return ConsolidationExceptionPolicies.consolidationExceptionBucket(item.projectedExposure());
    }
}
