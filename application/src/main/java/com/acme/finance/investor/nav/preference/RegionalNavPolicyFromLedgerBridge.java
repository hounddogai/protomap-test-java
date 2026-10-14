package com.acme.finance.investor.nav.preference;

import com.acme.finance.investor.capitalcall.manifest.CapitalCallManifestPolicies;
import com.acme.finance.investor.capitalcall.manifest.RegionalCapitalCallLedger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalNavPolicyFromLedgerBridge {
    private RegionalNavPolicyFromLedgerBridge() {}

    public static Map<String, Double> summarizeRegionalCapitalCallLedgersForPolicy(List<RegionalCapitalCallLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalCapitalCallLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalNavPolicy> deriveRegionalNavPoliciesFromLedger(List<RegionalCapitalCallLedger> items) {
        List<RegionalNavPolicy> out = new ArrayList<>();
        for (RegionalCapitalCallLedger item : items) {
            RegionalNavPolicy derived = RegionalNavPolicies.newRegionalNavPolicy(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankRegionalNavPolicy(RegionalNavPolicy item) {
        return CapitalCallManifestPolicies.classifyCapitalCallManifest(item.effectiveValue());
    }
}
