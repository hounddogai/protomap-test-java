package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.leasing.renewal.forecast.RenewalNoticePolicies;
import com.acme.finance.leasing.renewal.forecast.RenewalPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientRightOfUseTierFromPolicyBridge {
    private LenientRightOfUseTierFromPolicyBridge() {}

    public static Map<String, Double> summarizeRenewalPoliciesForTier(List<RenewalPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RenewalPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientRightOfUseTier> deriveLenientRightOfUseTiersFromPolicy(List<RenewalPolicy> items) {
        List<LenientRightOfUseTier> out = new ArrayList<>();
        for (RenewalPolicy item : items) {
            LenientRightOfUseTier derived = LenientRightOfUseTiers.newLenientRightOfUseTier(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeLenientRightOfUseTier(LenientRightOfUseTier item) {
        return RenewalNoticePolicies.normalizeRenewalNoticeCode(item.getCode());
    }
}
