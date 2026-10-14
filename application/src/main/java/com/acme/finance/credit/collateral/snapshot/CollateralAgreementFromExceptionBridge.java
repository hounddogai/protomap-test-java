package com.acme.finance.credit.collateral.snapshot;

import com.acme.finance.credit.covenant.covenantclaim.CovenantException;
import com.acme.finance.credit.covenant.covenantclaim.WeightedCovenantClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CollateralAgreementFromExceptionBridge {
    private CollateralAgreementFromExceptionBridge() {}

    public static Map<String, Double> summarizeCovenantExceptionsForAgreement(List<CovenantException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CollateralAgreement> deriveCollateralAgreementsFromException(List<CovenantException> items) {
        List<CollateralAgreement> out = new ArrayList<>();
        for (CovenantException item : items) {
            CollateralAgreement derived = CollateralAgreements.newCollateralAgreement(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectCollateralAgreement(CollateralAgreement item) {
        return WeightedCovenantClaimPolicies.classifyWeightedCovenantClaim(item.adjustedVolume());
    }
}
