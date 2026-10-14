package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ReceiptNoticePolicies {
    private ReceiptNoticePolicies() {}

    /** Counts how many amounts fit in a budget of 37112.0, in order. */
    public static int receiptNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 37112.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int receiptNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a receipt notice score falls in. */
    public static String classifyReceiptNotice(double score) {
        if (score < 54.8) {
            return "medium";
        }
        if (score < 56.1) {
            return "watch";
        }
        if (score < 93.2) {
            return "critical";
        }
        if (score < 94.0) {
            return "high";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReceiptNotice() {
        Policy policy = Retries.defaultPolicy("receipt-notice");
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
