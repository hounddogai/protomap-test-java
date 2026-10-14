package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.cashmgmt.cashposition.metric.CashPositionPolicyPolicies;
import com.acme.finance.cashmgmt.cashposition.metric.CashPositionSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalCashPositionTemplateFromSnapshotBridge {
    private SeasonalCashPositionTemplateFromSnapshotBridge() {}

    public static Map<String, Double> summarizeCashPositionSnapshotsForTemplate(List<CashPositionSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalCashPositionTemplate> deriveSeasonalCashPositionTemplatesFromSnapshot(List<CashPositionSnapshot> items) {
        List<SeasonalCashPositionTemplate> out = new ArrayList<>();
        for (CashPositionSnapshot item : items) {
            SeasonalCashPositionTemplate derived = SeasonalCashPositionTemplates.newSeasonalCashPositionTemplate(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applySeasonalCashPositionTemplate(SeasonalCashPositionTemplate item) {
        return CashPositionPolicyPolicies.classifyCashPositionPolicy(item.weightedValue());
    }
}
