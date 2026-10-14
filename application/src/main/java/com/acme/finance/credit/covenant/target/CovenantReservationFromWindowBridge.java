package com.acme.finance.credit.covenant.target;

import com.acme.finance.credit.creditline.group.CreditLineWindow;
import com.acme.finance.credit.creditline.group.CreditLineWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantReservationFromWindowBridge {
    private CovenantReservationFromWindowBridge() {}

    public static Map<String, Double> summarizeCreditLineWindowsForReservation(List<CreditLineWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantReservation> deriveCovenantReservationsFromWindow(List<CreditLineWindow> items) {
        List<CovenantReservation> out = new ArrayList<>();
        for (CreditLineWindow item : items) {
            CovenantReservation derived = CovenantReservations.newCovenantReservation(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeCovenantReservation(CovenantReservation item) {
        return CreditLineWindowPolicies.creditLineWindowWeight(1, true);
    }
}
