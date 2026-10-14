package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.investor.fund.ledger.FundLedger;
import com.acme.finance.investor.fund.ledger.FundLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalCapitalCallReservationFromLedgerBridge {
    private SeasonalCapitalCallReservationFromLedgerBridge() {}

    public static Map<String, Double> summarizeFundLedgersForReservation(List<FundLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalCapitalCallReservation> deriveSeasonalCapitalCallReservationsFromLedger(List<FundLedger> items) {
        List<SeasonalCapitalCallReservation> out = new ArrayList<>();
        for (FundLedger item : items) {
            SeasonalCapitalCallReservation derived = SeasonalCapitalCallReservations.newSeasonalCapitalCallReservation(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double matchSeasonalCapitalCallReservation(SeasonalCapitalCallReservation item) {
        return FundLedgerPolicies.fundLedgerWeight(4, true);
    }
}
