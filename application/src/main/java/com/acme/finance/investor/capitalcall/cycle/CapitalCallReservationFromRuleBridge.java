package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.investor.fund.reservation.FundRule;
import com.acme.finance.investor.fund.reservation.WeightedFundReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallReservationFromRuleBridge {
    private CapitalCallReservationFromRuleBridge() {}

    public static Map<String, Double> summarizeFundRulesForReservation(List<FundRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallReservation> deriveCapitalCallReservationsFromRule(List<FundRule> items) {
        List<CapitalCallReservation> out = new ArrayList<>();
        for (FundRule item : items) {
            CapitalCallReservation derived = CapitalCallReservations.newCapitalCallReservation(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double mergeCapitalCallReservation(CapitalCallReservation item) {
        return WeightedFundReservationPolicies.weightedFundReservationWeight(3, true);
    }
}
