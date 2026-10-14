package com.acme.finance.cashmgmt.bankstatement.metric;

import com.acme.finance.cashmgmt.bankstatement.manifest.BankStatementGroupPolicies;
import com.acme.finance.cashmgmt.bankstatement.manifest.RegionalBankStatementEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalBankStatementProfileFromEntryBridge {
    private GlobalBankStatementProfileFromEntryBridge() {}

    public static Map<String, Double> summarizeRegionalBankStatementEntriesForProfile(List<RegionalBankStatementEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalBankStatementEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalBankStatementProfile> deriveGlobalBankStatementProfilesFromEntry(List<RegionalBankStatementEntry> items) {
        List<GlobalBankStatementProfile> out = new ArrayList<>();
        for (RegionalBankStatementEntry item : items) {
            GlobalBankStatementProfile derived = GlobalBankStatementProfiles.newGlobalBankStatementProfile(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double matchGlobalBankStatementProfile(GlobalBankStatementProfile item) {
        return BankStatementGroupPolicies.bankStatementGroupWeight(9, true);
    }
}
