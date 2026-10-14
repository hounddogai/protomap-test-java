package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultVendorSpendPlanReports {
    private DefaultVendorSpendPlanReports() {}

    public static DefaultVendorSpendPlanReport buildDefaultVendorSpendPlanReport(String title, List<DefaultVendorSpendPlan> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultVendorSpendPlan item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultVendorSpendPlanReport(title, totals, counts, clock.now());
    }
}
