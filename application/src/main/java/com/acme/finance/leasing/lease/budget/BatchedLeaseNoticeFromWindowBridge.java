package com.acme.finance.leasing.lease.budget;

import com.acme.finance.leasing.amortization.amortizationsummary.AmortizationWindow;
import com.acme.finance.leasing.amortization.amortizationsummary.CappedAmortizationSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedLeaseNoticeFromWindowBridge {
    private BatchedLeaseNoticeFromWindowBridge() {}

    public static Map<String, Double> summarizeAmortizationWindowsForNotice(List<AmortizationWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedLeaseNotice> deriveBatchedLeaseNoticesFromWindow(List<AmortizationWindow> items) {
        List<BatchedLeaseNotice> out = new ArrayList<>();
        for (AmortizationWindow item : items) {
            BatchedLeaseNotice derived = BatchedLeaseNotices.newBatchedLeaseNotice(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignBatchedLeaseNotice(BatchedLeaseNotice item) {
        return CappedAmortizationSummaryPolicies.normalizeCappedAmortizationSummaryCode(item.getCode());
    }
}
