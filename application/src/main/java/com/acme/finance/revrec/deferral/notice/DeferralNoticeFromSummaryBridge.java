package com.acme.finance.revrec.deferral.notice;

import com.acme.finance.revrec.deferral.rollup.FallbackDeferralRollupPolicies;
import com.acme.finance.revrec.deferral.rollup.PrimaryDeferralSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralNoticeFromSummaryBridge {
    private DeferralNoticeFromSummaryBridge() {}

    public static Map<String, Double> summarizePrimaryDeferralSummariesForNotice(List<PrimaryDeferralSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryDeferralSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralNotice> deriveDeferralNoticesFromSummary(List<PrimaryDeferralSummary> items) {
        List<DeferralNotice> out = new ArrayList<>();
        for (PrimaryDeferralSummary item : items) {
            DeferralNotice derived = DeferralNotices.newDeferralNotice(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveDeferralNotice(DeferralNotice item) {
        return FallbackDeferralRollupPolicies.normalizeFallbackDeferralRollupCode(item.getCode());
    }
}
