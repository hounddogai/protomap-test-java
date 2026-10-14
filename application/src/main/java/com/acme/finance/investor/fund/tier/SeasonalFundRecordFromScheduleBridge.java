package com.acme.finance.investor.fund.tier;

import com.acme.finance.investor.capitalcall.calltier.CapitalCallExceptionPolicies;
import com.acme.finance.investor.capitalcall.calltier.CapitalCallSchedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalFundRecordFromScheduleBridge {
    private SeasonalFundRecordFromScheduleBridge() {}

    public static Map<String, Double> summarizeCapitalCallSchedulesForRecord(List<CapitalCallSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalFundRecord> deriveSeasonalFundRecordsFromSchedule(List<CapitalCallSchedule> items) {
        List<SeasonalFundRecord> out = new ArrayList<>();
        for (CapitalCallSchedule item : items) {
            SeasonalFundRecord derived = SeasonalFundRecords.newSeasonalFundRecord(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double settleSeasonalFundRecord(SeasonalFundRecord item) {
        return CapitalCallExceptionPolicies.capitalCallExceptionWeight(2, true);
    }
}
