package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.cashmgmt.pool.audit.LegacyPoolEntry;
import com.acme.finance.cashmgmt.pool.audit.RegionalPoolTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementBundleFromEntryBridge {
    private BankStatementBundleFromEntryBridge() {}

    public static Map<String, Double> summarizeLegacyPoolEntriesForBundle(List<LegacyPoolEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyPoolEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementBundle> deriveBankStatementBundlesFromEntry(List<LegacyPoolEntry> items) {
        List<BankStatementBundle> out = new ArrayList<>();
        for (LegacyPoolEntry item : items) {
            BankStatementBundle derived = BankStatementBundles.newBankStatementBundle(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateBankStatementBundle(BankStatementBundle item) {
        return RegionalPoolTierPolicies.normalizeRegionalPoolTierCode(item.getCode());
    }
}
