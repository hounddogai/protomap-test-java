package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.leasing.lease.exception.LeaseManifestPolicies;
import com.acme.finance.leasing.lease.exception.ManualLeaseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleOverrideFromExceptionBridge {
    private PaymentScheduleOverrideFromExceptionBridge() {}

    public static Map<String, Double> summarizeManualLeaseExceptionsForOverride(List<ManualLeaseException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualLeaseException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleOverride> derivePaymentScheduleOverridesFromException(List<ManualLeaseException> items) {
        List<PaymentScheduleOverride> out = new ArrayList<>();
        for (ManualLeaseException item : items) {
            PaymentScheduleOverride derived = PaymentScheduleOverrides.newPaymentScheduleOverride(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitPaymentScheduleOverride(PaymentScheduleOverride item) {
        return LeaseManifestPolicies.classifyLeaseManifest(item.weightedExposure());
    }
}
