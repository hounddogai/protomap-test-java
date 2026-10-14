package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.cashmgmt.bankstatement.rollup.BankStatementReservationPolicies;
import com.acme.finance.cashmgmt.bankstatement.rollup.BankStatementRollup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementRecordFromRollupBridge {
    private BankStatementRecordFromRollupBridge() {}

    public static Map<String, Double> summarizeBankStatementRollupsForRecord(List<BankStatementRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BankStatementRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementRecord> deriveBankStatementRecordsFromRollup(List<BankStatementRollup> items) {
        List<BankStatementRecord> out = new ArrayList<>();
        for (BankStatementRollup item : items) {
            BankStatementRecord derived = BankStatementRecords.newBankStatementRecord(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankBankStatementRecord(BankStatementRecord item) {
        return BankStatementReservationPolicies.bankStatementReservationBucket(item.effectiveTotal());
    }
}
