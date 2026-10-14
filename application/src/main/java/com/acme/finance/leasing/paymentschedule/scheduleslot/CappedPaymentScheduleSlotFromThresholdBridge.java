package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.leasing.lease.leasethreshold.LeaseRequestPolicies;
import com.acme.finance.leasing.lease.leasethreshold.SeasonalLeaseThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedPaymentScheduleSlotFromThresholdBridge {
    private CappedPaymentScheduleSlotFromThresholdBridge() {}

    public static Map<String, Double> summarizeSeasonalLeaseThresholdsForSlot(List<SeasonalLeaseThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalLeaseThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CappedPaymentScheduleSlot> deriveCappedPaymentScheduleSlotsFromThreshold(List<SeasonalLeaseThreshold> items) {
        List<CappedPaymentScheduleSlot> out = new ArrayList<>();
        for (SeasonalLeaseThreshold item : items) {
            CappedPaymentScheduleSlot derived = CappedPaymentScheduleSlots.newCappedPaymentScheduleSlot(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateCappedPaymentScheduleSlot(CappedPaymentScheduleSlot item) {
        return LeaseRequestPolicies.normalizeLeaseRequestCode(item.getCode());
    }
}
