package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CashPositionTemplatePolicies {
    private CashPositionTemplatePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCashPositionTemplate() {
        Policy policy = Retries.defaultPolicy("cash-position-template");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int cashPositionTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
