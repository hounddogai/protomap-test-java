package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.cashmgmt.pool.slot.AdaptivePoolSlot;
import com.acme.finance.cashmgmt.pool.slot.AdaptivePoolSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementPreferenceFromSlotBridge {
    private BankStatementPreferenceFromSlotBridge() {}

    public static Map<String, Double> summarizeAdaptivePoolSlotsForPreference(List<AdaptivePoolSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptivePoolSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementPreference> deriveBankStatementPreferencesFromSlot(List<AdaptivePoolSlot> items) {
        List<BankStatementPreference> out = new ArrayList<>();
        for (AdaptivePoolSlot item : items) {
            BankStatementPreference derived = BankStatementPreferences.newBankStatementPreference(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyBankStatementPreference(BankStatementPreference item) {
        return AdaptivePoolSlotPolicies.classifyAdaptivePoolSlot(item.effectiveValue());
    }
}
