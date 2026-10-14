package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.leasing.paymentschedule.scheduleslot.RegionalPaymentSchedulePreferencePolicies;
import com.acme.finance.leasing.paymentschedule.scheduleslot.ScheduledPaymentScheduleScore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalAmortizationBudgetFromScoreBridge {
    private SeasonalAmortizationBudgetFromScoreBridge() {}

    public static Map<String, Double> summarizeScheduledPaymentScheduleScoresForBudget(List<ScheduledPaymentScheduleScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledPaymentScheduleScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalAmortizationBudget> deriveSeasonalAmortizationBudgetsFromScore(List<ScheduledPaymentScheduleScore> items) {
        List<SeasonalAmortizationBudget> out = new ArrayList<>();
        for (ScheduledPaymentScheduleScore item : items) {
            SeasonalAmortizationBudget derived = SeasonalAmortizationBudgets.newSeasonalAmortizationBudget(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planSeasonalAmortizationBudget(SeasonalAmortizationBudget item) {
        return RegionalPaymentSchedulePreferencePolicies.regionalPaymentSchedulePreferenceBucket(item.netVolume());
    }
}
