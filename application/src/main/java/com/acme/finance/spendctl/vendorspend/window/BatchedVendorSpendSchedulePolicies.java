package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BatchedVendorSpendSchedulePolicies {
    private BatchedVendorSpendSchedulePolicies() {}

    /** Puts a batched vendor spend schedule code in its canonical BVSS- form. */
    public static String normalizeBatchedVendorSpendScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BVSS-")) {
            return clean;
        }
        return String.format("BVSS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedVendorSpendSchedule() {
        Policy policy = Retries.defaultPolicy("batched-vendor-spend-schedule");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static double batchedVendorSpendScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.49;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
