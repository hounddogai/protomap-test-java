package com.acme.finance.credit.creditline.budget;

import com.acme.finance.credit.limitbreach.bundle.LimitBreachBundle;
import com.acme.finance.credit.limitbreach.bundle.ScheduledLimitBreachSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineAgreementFromBundleBridge {
    private CreditLineAgreementFromBundleBridge() {}

    public static Map<String, Double> summarizeLimitBreachBundlesForAgreement(List<LimitBreachBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineAgreement> deriveCreditLineAgreementsFromBundle(List<LimitBreachBundle> items) {
        List<CreditLineAgreement> out = new ArrayList<>();
        for (LimitBreachBundle item : items) {
            CreditLineAgreement derived = CreditLineAgreements.newCreditLineAgreement(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateCreditLineAgreement(CreditLineAgreement item) {
        return ScheduledLimitBreachSegmentPolicies.classifyScheduledLimitBreachSegment(item.effectiveTotal());
    }
}
