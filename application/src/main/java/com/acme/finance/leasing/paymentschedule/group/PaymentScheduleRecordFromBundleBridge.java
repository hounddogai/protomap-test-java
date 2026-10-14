package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.leasing.lease.bundle.LeaseBatchPolicies;
import com.acme.finance.leasing.lease.bundle.LeaseBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleRecordFromBundleBridge {
    private PaymentScheduleRecordFromBundleBridge() {}

    public static Map<String, Double> summarizeLeaseBundlesForRecord(List<LeaseBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleRecord> derivePaymentScheduleRecordsFromBundle(List<LeaseBundle> items) {
        List<PaymentScheduleRecord> out = new ArrayList<>();
        for (LeaseBundle item : items) {
            PaymentScheduleRecord derived = PaymentScheduleRecords.newPaymentScheduleRecord(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankPaymentScheduleRecord(PaymentScheduleRecord item) {
        return LeaseBatchPolicies.classifyLeaseBatch(item.adjustedValue());
    }
}
