package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainRecordPolicies {
    private ApprovalChainRecordPolicies() {}

    public static String approvalChainRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeApprovalChainRecord() {
        Policy policy = Retries.defaultPolicy("approval-chain-record");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a approval chain record code in its canonical ACR- form. */
    public static String normalizeApprovalChainRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACR-")) {
            return clean;
        }
        return String.format("ACR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 75568.0, in order. */
    public static int approvalChainRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 75568.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
