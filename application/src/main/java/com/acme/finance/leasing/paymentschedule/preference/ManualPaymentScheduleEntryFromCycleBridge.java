package com.acme.finance.leasing.paymentschedule.preference;

import com.acme.finance.leasing.lease.leaserollup.LeaseCycle;
import com.acme.finance.leasing.lease.leaserollup.TieredLeaseRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualPaymentScheduleEntryFromCycleBridge {
    private ManualPaymentScheduleEntryFromCycleBridge() {}

    public static Map<String, Double> summarizeLeaseCyclesForEntry(List<LeaseCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualPaymentScheduleEntry> deriveManualPaymentScheduleEntriesFromCycle(List<LeaseCycle> items) {
        List<ManualPaymentScheduleEntry> out = new ArrayList<>();
        for (LeaseCycle item : items) {
            ManualPaymentScheduleEntry derived = ManualPaymentScheduleEntries.newManualPaymentScheduleEntry(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveManualPaymentScheduleEntry(ManualPaymentScheduleEntry item) {
        return TieredLeaseRollupPolicies.tieredLeaseRollupWeight(9, true);
    }
}
