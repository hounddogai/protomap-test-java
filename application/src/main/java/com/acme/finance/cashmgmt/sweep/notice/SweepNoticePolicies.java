package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class SweepNoticePolicies {
    private SweepNoticePolicies() {}

    /** Counts how many amounts fit in a budget of 18993.0, in order. */
    public static int sweepNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 18993.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSweepNotice() {
        Policy policy = Retries.defaultPolicy("sweep-notice");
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

    /** Puts a sweep notice code in its canonical SN- form. */
    public static String normalizeSweepNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SN-")) {
            return clean;
        }
        return String.format("SN-%s", clean.replace(" ", "-"));
    }
}
