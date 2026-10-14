package com.acme.finance.cashmgmt.cashposition.overrideitem;

import com.acme.finance.cashmgmt.forecast.slot.ForecastRecord;
import com.acme.finance.cashmgmt.forecast.slot.ForecastRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionOverrideFromRecordBridge {
    private CashPositionOverrideFromRecordBridge() {}

    public static Map<String, Double> summarizeForecastRecordsForOverride(List<ForecastRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionOverride> deriveCashPositionOverridesFromRecord(List<ForecastRecord> items) {
        List<CashPositionOverride> out = new ArrayList<>();
        for (ForecastRecord item : items) {
            CashPositionOverride derived = CashPositionOverrides.newCashPositionOverride(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceCashPositionOverride(CashPositionOverride item) {
        return ForecastRecordPolicies.normalizeForecastRecordCode(item.getCode());
    }
}
