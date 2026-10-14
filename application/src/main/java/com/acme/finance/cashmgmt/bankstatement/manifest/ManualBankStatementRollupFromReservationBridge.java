package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.cashmgmt.cashposition.agreement.CashPositionReservation;
import com.acme.finance.cashmgmt.cashposition.agreement.CashPositionReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualBankStatementRollupFromReservationBridge {
    private ManualBankStatementRollupFromReservationBridge() {}

    public static Map<String, Double> summarizeCashPositionReservationsForRollup(List<CashPositionReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ManualBankStatementRollup> deriveManualBankStatementRollupsFromReservation(List<CashPositionReservation> items) {
        List<ManualBankStatementRollup> out = new ArrayList<>();
        for (CashPositionReservation item : items) {
            ManualBankStatementRollup derived = ManualBankStatementRollups.newManualBankStatementRollup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankManualBankStatementRollup(ManualBankStatementRollup item) {
        return CashPositionReservationPolicies.normalizeCashPositionReservationCode(item.getCode());
    }
}
