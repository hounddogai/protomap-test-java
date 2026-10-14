package com.acme.finance.investor.fund.batch;

import com.acme.finance.investor.nav.digest.NavPolicy;
import com.acme.finance.investor.nav.digest.RollingNavDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundPreferenceFromPolicyBridge {
    private FundPreferenceFromPolicyBridge() {}

    public static Map<String, Double> summarizeNavPoliciesForPreference(List<NavPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NavPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<FundPreference> deriveFundPreferencesFromPolicy(List<NavPolicy> items) {
        List<FundPreference> out = new ArrayList<>();
        for (NavPolicy item : items) {
            FundPreference derived = FundPreferences.newFundPreference(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitFundPreference(FundPreference item) {
        return RollingNavDigestPolicies.rollingNavDigestBucket(item.adjustedValue());
    }
}
