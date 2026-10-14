package com.acme.finance.closeops.accrual.summary;

import com.acme.finance.closeops.consolidation.pendingconsolidationrule.GlobalConsolidationRollupPolicies;
import com.acme.finance.closeops.consolidation.pendingconsolidationrule.LenientConsolidationRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualReservationFromRuleBridge {
    private AccrualReservationFromRuleBridge() {}

    public static Map<String, Double> summarizeLenientConsolidationRulesForReservation(List<LenientConsolidationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientConsolidationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualReservation> deriveAccrualReservationsFromRule(List<LenientConsolidationRule> items) {
        List<AccrualReservation> out = new ArrayList<>();
        for (LenientConsolidationRule item : items) {
            AccrualReservation derived = AccrualReservations.newAccrualReservation(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleAccrualReservation(AccrualReservation item) {
        return GlobalConsolidationRollupPolicies.classifyGlobalConsolidationRollup(item.weightedLoad());
    }
}
