package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.cashmgmt.forecast.budget.BatchedForecastException;
import com.acme.finance.cashmgmt.forecast.budget.BatchedForecastExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredCashPositionAuditFromExceptionBridge {
    private TieredCashPositionAuditFromExceptionBridge() {}

    public static Map<String, Double> summarizeBatchedForecastExceptionsForAudit(List<BatchedForecastException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedForecastException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TieredCashPositionAudit> deriveTieredCashPositionAuditsFromException(List<BatchedForecastException> items) {
        List<TieredCashPositionAudit> out = new ArrayList<>();
        for (BatchedForecastException item : items) {
            TieredCashPositionAudit derived = TieredCashPositionAudits.newTieredCashPositionAudit(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreTieredCashPositionAudit(TieredCashPositionAudit item) {
        return BatchedForecastExceptionPolicies.normalizeBatchedForecastExceptionCode(item.getCode());
    }
}
