package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.cashmgmt.bankstatement.statementclaim.AdaptiveBankStatementQuota;
import com.acme.finance.cashmgmt.bankstatement.statementclaim.AdaptiveBankStatementQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionReservationFromQuotaBridge {
    private CashPositionReservationFromQuotaBridge() {}

    public static Map<String, Double> summarizeAdaptiveBankStatementQuotasForReservation(List<AdaptiveBankStatementQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveBankStatementQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionReservation> deriveCashPositionReservationsFromQuota(List<AdaptiveBankStatementQuota> items) {
        List<CashPositionReservation> out = new ArrayList<>();
        for (AdaptiveBankStatementQuota item : items) {
            CashPositionReservation derived = CashPositionReservations.newCashPositionReservation(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double matchCashPositionReservation(CashPositionReservation item) {
        return AdaptiveBankStatementQuotaPolicies.adaptiveBankStatementQuotaWeight(2, true);
    }
}
