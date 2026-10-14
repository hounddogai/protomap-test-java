package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.leasing.lease.notice.LeaseNotice;
import com.acme.finance.leasing.lease.notice.LeaseOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleEntryFromNoticeBridge {
    private PaymentScheduleEntryFromNoticeBridge() {}

    public static Map<String, Double> summarizeLeaseNoticesForEntry(List<LeaseNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleEntry> derivePaymentScheduleEntriesFromNotice(List<LeaseNotice> items) {
        List<PaymentScheduleEntry> out = new ArrayList<>();
        for (LeaseNotice item : items) {
            PaymentScheduleEntry derived = PaymentScheduleEntries.newPaymentScheduleEntry(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scorePaymentScheduleEntry(PaymentScheduleEntry item) {
        return LeaseOverridePolicies.leaseOverrideWeight(3, true);
    }
}
