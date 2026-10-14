package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.cashmgmt.bankstatement.statementoverride.BankStatementPreferencePolicies;
import com.acme.finance.cashmgmt.bankstatement.statementoverride.FallbackBankStatementOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalCashPositionBundleFromOverrideBridge {
    private RegionalCashPositionBundleFromOverrideBridge() {}

    public static Map<String, Double> summarizeFallbackBankStatementOverridesForBundle(List<FallbackBankStatementOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackBankStatementOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalCashPositionBundle> deriveRegionalCashPositionBundlesFromOverride(List<FallbackBankStatementOverride> items) {
        List<RegionalCashPositionBundle> out = new ArrayList<>();
        for (FallbackBankStatementOverride item : items) {
            RegionalCashPositionBundle derived = RegionalCashPositionBundles.newRegionalCashPositionBundle(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateRegionalCashPositionBundle(RegionalCashPositionBundle item) {
        return BankStatementPreferencePolicies.bankStatementPreferenceBucket(item.netExposure());
    }
}
