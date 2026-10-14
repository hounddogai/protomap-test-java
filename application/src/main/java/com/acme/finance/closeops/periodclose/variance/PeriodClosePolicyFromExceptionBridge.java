package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.closeops.reconciliation.agreement.RegionalReconciliationException;
import com.acme.finance.closeops.reconciliation.agreement.RegionalReconciliationExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodClosePolicyFromExceptionBridge {
    private PeriodClosePolicyFromExceptionBridge() {}

    public static Map<String, Double> summarizeRegionalReconciliationExceptionsForPolicy(List<RegionalReconciliationException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalReconciliationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodClosePolicy> derivePeriodClosePoliciesFromException(List<RegionalReconciliationException> items) {
        List<PeriodClosePolicy> out = new ArrayList<>();
        for (RegionalReconciliationException item : items) {
            PeriodClosePolicy derived = PeriodClosePolicies.newPeriodClosePolicy(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignPeriodClosePolicy(PeriodClosePolicy item) {
        return RegionalReconciliationExceptionPolicies.regionalReconciliationExceptionBucket(item.netTotal());
    }
}
