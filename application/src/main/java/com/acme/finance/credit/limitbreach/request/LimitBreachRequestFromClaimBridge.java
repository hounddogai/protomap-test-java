package com.acme.finance.credit.limitbreach.request;

import com.acme.finance.credit.covenant.notice.CovenantBatchPolicies;
import com.acme.finance.credit.covenant.notice.TieredCovenantClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachRequestFromClaimBridge {
    private LimitBreachRequestFromClaimBridge() {}

    public static Map<String, Double> summarizeTieredCovenantClaimsForRequest(List<TieredCovenantClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredCovenantClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachRequest> deriveLimitBreachRequestsFromClaim(List<TieredCovenantClaim> items) {
        List<LimitBreachRequest> out = new ArrayList<>();
        for (TieredCovenantClaim item : items) {
            LimitBreachRequest derived = LimitBreachRequests.newLimitBreachRequest(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateLimitBreachRequest(LimitBreachRequest item) {
        return CovenantBatchPolicies.classifyCovenantBatch(item.measuredValue());
    }
}
