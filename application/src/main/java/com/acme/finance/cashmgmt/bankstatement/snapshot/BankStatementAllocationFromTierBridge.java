package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.cashmgmt.cashposition.forecast.CashPositionTier;
import com.acme.finance.cashmgmt.cashposition.forecast.CashPositionTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementAllocationFromTierBridge {
    private BankStatementAllocationFromTierBridge() {}

    public static Map<String, Double> summarizeCashPositionTiersForAllocation(List<CashPositionTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementAllocation> deriveBankStatementAllocationsFromTier(List<CashPositionTier> items) {
        List<BankStatementAllocation> out = new ArrayList<>();
        for (CashPositionTier item : items) {
            BankStatementAllocation derived = BankStatementAllocations.newBankStatementAllocation(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeBankStatementAllocation(BankStatementAllocation item) {
        return CashPositionTierPolicies.normalizeCashPositionTierCode(item.getCode());
    }
}
