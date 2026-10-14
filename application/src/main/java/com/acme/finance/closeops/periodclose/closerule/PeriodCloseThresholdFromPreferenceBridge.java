package com.acme.finance.closeops.periodclose.closerule;

import com.acme.finance.closeops.journal.schedule.DefaultJournalPreference;
import com.acme.finance.closeops.journal.schedule.SeasonalJournalSchedulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseThresholdFromPreferenceBridge {
    private PeriodCloseThresholdFromPreferenceBridge() {}

    public static Map<String, Double> summarizeDefaultJournalPreferencesForThreshold(List<DefaultJournalPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultJournalPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseThreshold> derivePeriodCloseThresholdsFromPreference(List<DefaultJournalPreference> items) {
        List<PeriodCloseThreshold> out = new ArrayList<>();
        for (DefaultJournalPreference item : items) {
            PeriodCloseThreshold derived = PeriodCloseThresholds.newPeriodCloseThreshold(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balancePeriodCloseThreshold(PeriodCloseThreshold item) {
        return SeasonalJournalSchedulePolicies.classifySeasonalJournalSchedule(item.effectiveValue());
    }
}
