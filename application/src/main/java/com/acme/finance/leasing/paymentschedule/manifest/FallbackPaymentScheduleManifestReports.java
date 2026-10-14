package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackPaymentScheduleManifestReports {
    private FallbackPaymentScheduleManifestReports() {}

    public static FallbackPaymentScheduleManifestReport buildFallbackPaymentScheduleManifestReport(String title, List<FallbackPaymentScheduleManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackPaymentScheduleManifest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackPaymentScheduleManifestReport(title, totals, counts, clock.now());
    }
}
