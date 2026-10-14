package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.cashmgmt.bankstatement.manifest.BankStatementGroup;
import com.acme.finance.cashmgmt.bankstatement.manifest.RegionalBankStatementEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackSweepLedgerFromGroupBridge {
    private FallbackSweepLedgerFromGroupBridge() {}

    public static Map<String, Double> summarizeBankStatementGroupsForLedger(List<BankStatementGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BankStatementGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackSweepLedger> deriveFallbackSweepLedgersFromGroup(List<BankStatementGroup> items) {
        List<FallbackSweepLedger> out = new ArrayList<>();
        for (BankStatementGroup item : items) {
            FallbackSweepLedger derived = FallbackSweepLedgers.newFallbackSweepLedger(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyFallbackSweepLedger(FallbackSweepLedger item) {
        return RegionalBankStatementEntryPolicies.normalizeRegionalBankStatementEntryCode(item.getCode());
    }
}
