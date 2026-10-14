package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.cashmgmt.cashposition.request.CashPositionCheckpoint;
import com.acme.finance.cashmgmt.cashposition.request.CashPositionRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementReservationFromCheckpointBridge {
    private BankStatementReservationFromCheckpointBridge() {}

    public static Map<String, Double> summarizeCashPositionCheckpointsForReservation(List<CashPositionCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementReservation> deriveBankStatementReservationsFromCheckpoint(List<CashPositionCheckpoint> items) {
        List<BankStatementReservation> out = new ArrayList<>();
        for (CashPositionCheckpoint item : items) {
            BankStatementReservation derived = BankStatementReservations.newBankStatementReservation(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveBankStatementReservation(BankStatementReservation item) {
        return CashPositionRequestPolicies.cashPositionRequestBucket(item.effectiveLoad());
    }
}
