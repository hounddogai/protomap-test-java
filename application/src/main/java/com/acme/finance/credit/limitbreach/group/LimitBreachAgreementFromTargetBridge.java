package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.credit.covenant.target.CovenantReservationPolicies;
import com.acme.finance.credit.covenant.target.CovenantTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachAgreementFromTargetBridge {
    private LimitBreachAgreementFromTargetBridge() {}

    public static Map<String, Double> summarizeCovenantTargetsForAgreement(List<CovenantTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachAgreement> deriveLimitBreachAgreementsFromTarget(List<CovenantTarget> items) {
        List<LimitBreachAgreement> out = new ArrayList<>();
        for (CovenantTarget item : items) {
            LimitBreachAgreement derived = LimitBreachAgreements.newLimitBreachAgreement(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeLimitBreachAgreement(LimitBreachAgreement item) {
        return CovenantReservationPolicies.covenantReservationWeight(7, true);
    }
}
