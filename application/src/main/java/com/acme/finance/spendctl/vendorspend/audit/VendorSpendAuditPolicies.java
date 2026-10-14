package com.acme.finance.spendctl.vendorspend.audit;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class VendorSpendAuditPolicies {
    private VendorSpendAuditPolicies() {}

    public static String vendorSpendAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double vendorSpendAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVendorSpendAudit() {
        Policy policy = Retries.defaultPolicy("vendor-spend-audit");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
