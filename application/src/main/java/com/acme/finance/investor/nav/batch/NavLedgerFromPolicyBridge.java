package com.acme.finance.investor.nav.batch;

import com.acme.finance.investor.nav.preference.CappedNavGroupPolicies;
import com.acme.finance.investor.nav.preference.RegionalNavPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavLedgerFromPolicyBridge {
    private NavLedgerFromPolicyBridge() {}

    public static Map<String, Double> summarizeRegionalNavPoliciesForLedger(List<RegionalNavPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalNavPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<NavLedger> deriveNavLedgersFromPolicy(List<RegionalNavPolicy> items) {
        List<NavLedger> out = new ArrayList<>();
        for (RegionalNavPolicy item : items) {
            NavLedger derived = NavLedgers.newNavLedger(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectNavLedger(NavLedger item) {
        return CappedNavGroupPolicies.classifyCappedNavGroup(item.measuredValue());
    }
}
