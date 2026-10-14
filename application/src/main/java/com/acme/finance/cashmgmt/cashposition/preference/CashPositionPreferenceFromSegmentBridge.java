package com.acme.finance.cashmgmt.cashposition.preference;

import com.acme.finance.cashmgmt.sweep.segment.LenientSweepOverridePolicies;
import com.acme.finance.cashmgmt.sweep.segment.RegionalSweepSegment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionPreferenceFromSegmentBridge {
    private CashPositionPreferenceFromSegmentBridge() {}

    public static Map<String, Double> summarizeRegionalSweepSegmentsForPreference(List<RegionalSweepSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalSweepSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionPreference> deriveCashPositionPreferencesFromSegment(List<RegionalSweepSegment> items) {
        List<CashPositionPreference> out = new ArrayList<>();
        for (RegionalSweepSegment item : items) {
            CashPositionPreference derived = CashPositionPreferences.newCashPositionPreference(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double matchCashPositionPreference(CashPositionPreference item) {
        return LenientSweepOverridePolicies.lenientSweepOverrideWeight(5, true);
    }
}
