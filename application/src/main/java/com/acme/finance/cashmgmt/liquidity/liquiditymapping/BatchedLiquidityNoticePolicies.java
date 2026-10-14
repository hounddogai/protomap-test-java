package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class BatchedLiquidityNoticePolicies {
    private BatchedLiquidityNoticePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedLiquidityNotice() {
        Policy policy = Retries.defaultPolicy("batched-liquidity-notice");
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

    /** Puts a batched liquidity notice code in its canonical BLN- form. */
    public static String normalizeBatchedLiquidityNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BLN-")) {
            return clean;
        }
        return String.format("BLN-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 37737.0, in order. */
    public static int batchedLiquidityNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 37737.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String batchedLiquidityNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
