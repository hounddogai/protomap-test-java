package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.regreport.template.assignment.BatchedTemplateCyclePolicies;
import com.acme.finance.regreport.template.assignment.TemplateForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingBaselineFromForecastBridge {
    private FilingBaselineFromForecastBridge() {}

    public static Map<String, Double> summarizeTemplateForecastsForBaseline(List<TemplateForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<FilingBaseline> deriveFilingBaselinesFromForecast(List<TemplateForecast> items) {
        List<FilingBaseline> out = new ArrayList<>();
        for (TemplateForecast item : items) {
            FilingBaseline derived = FilingBaselines.newFilingBaseline(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreFilingBaseline(FilingBaseline item) {
        return BatchedTemplateCyclePolicies.batchedTemplateCycleBucket(item.projectedExposure());
    }
}
