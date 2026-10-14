package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.cashmgmt.cashposition.audit.TieredCashPositionAudit;
import com.acme.finance.cashmgmt.cashposition.audit.TieredCashPositionAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingForecastDraftFromAuditBridge {
    private RollingForecastDraftFromAuditBridge() {}

    public static Map<String, Double> summarizeTieredCashPositionAuditsForDraft(List<TieredCashPositionAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredCashPositionAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RollingForecastDraft> deriveRollingForecastDraftsFromAudit(List<TieredCashPositionAudit> items) {
        List<RollingForecastDraft> out = new ArrayList<>();
        for (TieredCashPositionAudit item : items) {
            RollingForecastDraft derived = RollingForecastDrafts.newRollingForecastDraft(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double matchRollingForecastDraft(RollingForecastDraft item) {
        return TieredCashPositionAuditPolicies.tieredCashPositionAuditWeight(9, true);
    }
}
