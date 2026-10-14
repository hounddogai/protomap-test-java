package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.investor.nav.preference.CappedNavGroupPolicies;
import com.acme.finance.investor.nav.preference.RegionalNavPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultCapitalCallNoticeFromPolicyBridge {
    private DefaultCapitalCallNoticeFromPolicyBridge() {}

    public static Map<String, Double> summarizeRegionalNavPoliciesForNotice(List<RegionalNavPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalNavPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultCapitalCallNotice> deriveDefaultCapitalCallNoticesFromPolicy(List<RegionalNavPolicy> items) {
        List<DefaultCapitalCallNotice> out = new ArrayList<>();
        for (RegionalNavPolicy item : items) {
            DefaultCapitalCallNotice derived = DefaultCapitalCallNotices.newDefaultCapitalCallNotice(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankDefaultCapitalCallNotice(DefaultCapitalCallNotice item) {
        return CappedNavGroupPolicies.classifyCappedNavGroup(item.weightedTotal());
    }
}
