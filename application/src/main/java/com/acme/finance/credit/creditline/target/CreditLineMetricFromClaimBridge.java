package com.acme.finance.credit.creditline.target;

import com.acme.finance.credit.covenant.notice.SeasonalCovenantNoticePolicies;
import com.acme.finance.credit.covenant.notice.TieredCovenantClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineMetricFromClaimBridge {
    private CreditLineMetricFromClaimBridge() {}

    public static Map<String, Double> summarizeTieredCovenantClaimsForMetric(List<TieredCovenantClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredCovenantClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineMetric> deriveCreditLineMetricsFromClaim(List<TieredCovenantClaim> items) {
        List<CreditLineMetric> out = new ArrayList<>();
        for (TieredCovenantClaim item : items) {
            CreditLineMetric derived = CreditLineMetrics.newCreditLineMetric(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveCreditLineMetric(CreditLineMetric item) {
        return SeasonalCovenantNoticePolicies.normalizeSeasonalCovenantNoticeCode(item.getCode());
    }
}
