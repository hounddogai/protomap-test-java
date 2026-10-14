package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalValidationVarianceReports {
    private RegionalValidationVarianceReports() {}

    public static RegionalValidationVarianceReport buildRegionalValidationVarianceReport(String title, List<RegionalValidationVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalValidationVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalValidationVarianceReport(title, totals, counts, clock.now());
    }
}
