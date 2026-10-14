package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.closeops.reconciliation.rule.ReconciliationReservation;
import com.acme.finance.closeops.reconciliation.rule.ReconciliationRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictAccrualTargetFromReservationBridge {
    private StrictAccrualTargetFromReservationBridge() {}

    public static Map<String, Double> summarizeReconciliationReservationsForTarget(List<ReconciliationReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReconciliationReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictAccrualTarget> deriveStrictAccrualTargetsFromReservation(List<ReconciliationReservation> items) {
        List<StrictAccrualTarget> out = new ArrayList<>();
        for (ReconciliationReservation item : items) {
            StrictAccrualTarget derived = StrictAccrualTargets.newStrictAccrualTarget(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyStrictAccrualTarget(StrictAccrualTarget item) {
        return ReconciliationRulePolicies.classifyReconciliationRule(item.adjustedExposure());
    }
}
