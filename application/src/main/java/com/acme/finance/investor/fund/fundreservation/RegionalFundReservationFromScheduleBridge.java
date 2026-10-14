package com.acme.finance.investor.fund.fundreservation;

import com.acme.finance.investor.allocation.rule.AllocationSchedule;
import com.acme.finance.investor.allocation.rule.RegionalAllocationRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalFundReservationFromScheduleBridge {
    private RegionalFundReservationFromScheduleBridge() {}

    public static Map<String, Double> summarizeAllocationSchedulesForReservation(List<AllocationSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalFundReservation> deriveRegionalFundReservationsFromSchedule(List<AllocationSchedule> items) {
        List<RegionalFundReservation> out = new ArrayList<>();
        for (AllocationSchedule item : items) {
            RegionalFundReservation derived = RegionalFundReservations.newRegionalFundReservation(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectRegionalFundReservation(RegionalFundReservation item) {
        return RegionalAllocationRulePolicies.normalizeRegionalAllocationRuleCode(item.getCode());
    }
}
