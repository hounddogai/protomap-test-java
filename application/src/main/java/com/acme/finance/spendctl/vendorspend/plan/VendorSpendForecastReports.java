package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendForecastReports {
    private VendorSpendForecastReports() {}

    public static VendorSpendForecastReport buildVendorSpendForecastReport(String title, List<VendorSpendForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (VendorSpendForecast item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new VendorSpendForecastReport(title, totals, counts, clock.now());
    }
}
