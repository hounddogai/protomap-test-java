package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.spendctl.vendorspend.draft.VendorSpendSummary;
import com.acme.finance.spendctl.vendorspend.draft.VendorSpendSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalVendorSpendScheduleFromSummaryBridge {
    private SeasonalVendorSpendScheduleFromSummaryBridge() {}

    public static Map<String, Double> summarizeVendorSpendSummariesForSchedule(List<VendorSpendSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalVendorSpendSchedule> deriveSeasonalVendorSpendSchedulesFromSummary(List<VendorSpendSummary> items) {
        List<SeasonalVendorSpendSchedule> out = new ArrayList<>();
        for (VendorSpendSummary item : items) {
            SeasonalVendorSpendSchedule derived = SeasonalVendorSpendSchedules.newSeasonalVendorSpendSchedule(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitSeasonalVendorSpendSchedule(SeasonalVendorSpendSchedule item) {
        return VendorSpendSummaryPolicies.normalizeVendorSpendSummaryCode(item.getCode());
    }
}
