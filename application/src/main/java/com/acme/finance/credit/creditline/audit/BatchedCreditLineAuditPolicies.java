package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedCreditLineAuditPolicies {
    private BatchedCreditLineAuditPolicies() {}

    public static String batchedCreditLineAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int batchedCreditLineAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
