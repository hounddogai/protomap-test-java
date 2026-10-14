package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.credit.creditline.audit.BatchedCreditLineAudit;
import com.acme.finance.credit.creditline.audit.GlobalCreditLineTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachForecastFromAuditBridge {
    private LimitBreachForecastFromAuditBridge() {}

    public static Map<String, Double> summarizeBatchedCreditLineAuditsForForecast(List<BatchedCreditLineAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedCreditLineAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachForecast> deriveLimitBreachForecastsFromAudit(List<BatchedCreditLineAudit> items) {
        List<LimitBreachForecast> out = new ArrayList<>();
        for (BatchedCreditLineAudit item : items) {
            LimitBreachForecast derived = LimitBreachForecasts.newLimitBreachForecast(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveLimitBreachForecast(LimitBreachForecast item) {
        return GlobalCreditLineTargetPolicies.classifyGlobalCreditLineTarget(item.weightedVolume());
    }
}
