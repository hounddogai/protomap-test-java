package com.acme.finance.credit.limitbreach.request;

import com.acme.finance.credit.creditline.recorditem.CreditLineRecordPolicies;
import com.acme.finance.credit.creditline.recorditem.CreditLineSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachRequestFromSummaryBridge {
    private LimitBreachRequestFromSummaryBridge() {}

    public static Map<String, Double> summarizeCreditLineSummariesForRequest(List<CreditLineSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachRequest> deriveLimitBreachRequestsFromSummary(List<CreditLineSummary> items) {
        List<LimitBreachRequest> out = new ArrayList<>();
        for (CreditLineSummary item : items) {
            LimitBreachRequest derived = LimitBreachRequests.newLimitBreachRequest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitLimitBreachRequest(LimitBreachRequest item) {
        return CreditLineRecordPolicies.creditLineRecordBucket(item.measuredValue());
    }
}
