package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.leasing.remeasurement.quota.RemeasurementQuota;
import com.acme.finance.leasing.remeasurement.quota.WeightedRemeasurementBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationNoticeFromQuotaBridge {
    private AmortizationNoticeFromQuotaBridge() {}

    public static Map<String, Double> summarizeRemeasurementQuotasForNotice(List<RemeasurementQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationNotice> deriveAmortizationNoticesFromQuota(List<RemeasurementQuota> items) {
        List<AmortizationNotice> out = new ArrayList<>();
        for (RemeasurementQuota item : items) {
            AmortizationNotice derived = AmortizationNotices.newAmortizationNotice(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveAmortizationNotice(AmortizationNotice item) {
        return WeightedRemeasurementBatchPolicies.weightedRemeasurementBatchBucket(item.weightedLoad());
    }
}
