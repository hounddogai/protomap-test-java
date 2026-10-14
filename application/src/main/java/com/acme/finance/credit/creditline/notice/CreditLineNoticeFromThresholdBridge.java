package com.acme.finance.credit.creditline.notice;

import com.acme.finance.credit.covenant.threshold.StrictCovenantThreshold;
import com.acme.finance.credit.covenant.threshold.StrictCovenantThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineNoticeFromThresholdBridge {
    private CreditLineNoticeFromThresholdBridge() {}

    public static Map<String, Double> summarizeStrictCovenantThresholdsForNotice(List<StrictCovenantThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictCovenantThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineNotice> deriveCreditLineNoticesFromThreshold(List<StrictCovenantThreshold> items) {
        List<CreditLineNotice> out = new ArrayList<>();
        for (StrictCovenantThreshold item : items) {
            CreditLineNotice derived = CreditLineNotices.newCreditLineNotice(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateCreditLineNotice(CreditLineNotice item) {
        return StrictCovenantThresholdPolicies.normalizeStrictCovenantThresholdCode(item.getCode());
    }
}
