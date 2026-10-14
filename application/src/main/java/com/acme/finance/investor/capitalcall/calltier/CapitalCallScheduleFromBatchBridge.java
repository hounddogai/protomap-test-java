package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.investor.nav.batch.NavBatch;
import com.acme.finance.investor.nav.batch.NavLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallScheduleFromBatchBridge {
    private CapitalCallScheduleFromBatchBridge() {}

    public static Map<String, Double> summarizeNavBatchesForSchedule(List<NavBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NavBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallSchedule> deriveCapitalCallSchedulesFromBatch(List<NavBatch> items) {
        List<CapitalCallSchedule> out = new ArrayList<>();
        for (NavBatch item : items) {
            CapitalCallSchedule derived = CapitalCallSchedules.newCapitalCallSchedule(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeCapitalCallSchedule(CapitalCallSchedule item) {
        return NavLedgerPolicies.navLedgerBucket(item.netVolume());
    }
}
