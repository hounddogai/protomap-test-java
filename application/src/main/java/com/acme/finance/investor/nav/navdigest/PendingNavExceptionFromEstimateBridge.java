package com.acme.finance.investor.nav.navdigest;

import com.acme.finance.investor.capitalcall.primarycallestimate.FallbackCapitalCallAssignmentPolicies;
import com.acme.finance.investor.capitalcall.primarycallestimate.RollingCapitalCallEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingNavExceptionFromEstimateBridge {
    private PendingNavExceptionFromEstimateBridge() {}

    public static Map<String, Double> summarizeRollingCapitalCallEstimatesForException(List<RollingCapitalCallEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingCapitalCallEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingNavException> derivePendingNavExceptionsFromEstimate(List<RollingCapitalCallEstimate> items) {
        List<PendingNavException> out = new ArrayList<>();
        for (RollingCapitalCallEstimate item : items) {
            PendingNavException derived = PendingNavExceptions.newPendingNavException(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankPendingNavException(PendingNavException item) {
        return FallbackCapitalCallAssignmentPolicies.fallbackCapitalCallAssignmentBucket(item.measuredValue());
    }
}
