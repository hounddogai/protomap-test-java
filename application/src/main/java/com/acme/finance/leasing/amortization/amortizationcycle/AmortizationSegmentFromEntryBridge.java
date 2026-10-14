package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.leasing.paymentschedule.preference.ManualPaymentScheduleEntry;
import com.acme.finance.leasing.paymentschedule.preference.PaymentSchedulePreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationSegmentFromEntryBridge {
    private AmortizationSegmentFromEntryBridge() {}

    public static Map<String, Double> summarizeManualPaymentScheduleEntriesForSegment(List<ManualPaymentScheduleEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualPaymentScheduleEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationSegment> deriveAmortizationSegmentsFromEntry(List<ManualPaymentScheduleEntry> items) {
        List<AmortizationSegment> out = new ArrayList<>();
        for (ManualPaymentScheduleEntry item : items) {
            AmortizationSegment derived = AmortizationSegments.newAmortizationSegment(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectAmortizationSegment(AmortizationSegment item) {
        return PaymentSchedulePreferencePolicies.paymentSchedulePreferenceBucket(item.projectedVolume());
    }
}
