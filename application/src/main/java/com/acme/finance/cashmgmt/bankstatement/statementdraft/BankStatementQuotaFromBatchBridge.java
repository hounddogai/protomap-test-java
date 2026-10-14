package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import com.acme.finance.cashmgmt.sweep.batch.SweepBatch;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementQuotaFromBatchBridge {
    private BankStatementQuotaFromBatchBridge() {}

    public static Map<String, Double> summarizeSweepBatchesForQuota(List<SweepBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementQuota> deriveBankStatementQuotasFromBatch(List<SweepBatch> items) {
        List<BankStatementQuota> out = new ArrayList<>();
        for (SweepBatch item : items) {
            BankStatementQuota derived = BankStatementQuotas.newBankStatementQuota(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }
}
