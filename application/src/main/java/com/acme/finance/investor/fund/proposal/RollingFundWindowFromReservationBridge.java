package com.acme.finance.investor.fund.proposal;

import com.acme.finance.investor.capitalcall.request.GlobalCapitalCallReservationPolicies;
import com.acme.finance.investor.capitalcall.request.SeasonalCapitalCallReservation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingFundWindowFromReservationBridge {
    private RollingFundWindowFromReservationBridge() {}

    public static Map<String, Double> summarizeSeasonalCapitalCallReservationsForWindow(List<SeasonalCapitalCallReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalCapitalCallReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RollingFundWindow> deriveRollingFundWindowsFromReservation(List<SeasonalCapitalCallReservation> items) {
        List<RollingFundWindow> out = new ArrayList<>();
        for (SeasonalCapitalCallReservation item : items) {
            RollingFundWindow derived = RollingFundWindows.newRollingFundWindow(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planRollingFundWindow(RollingFundWindow item) {
        return GlobalCapitalCallReservationPolicies.globalCapitalCallReservationWeight(7, true);
    }
}
