package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BankStatementWindowPolicies {
    private BankStatementWindowPolicies() {}

    /** Names the band a bank statement window score falls in. */
    public static String classifyBankStatementWindow(double score) {
        if (score < 17.9) {
            return "critical";
        }
        if (score < 35.3) {
            return "medium";
        }
        return "high";
    }

    public static String bankStatementWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a bank statement window code in its canonical BSW- form. */
    public static String normalizeBankStatementWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSW-")) {
            return clean;
        }
        return String.format("BSW-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBankStatementWindow() {
        Policy policy = Retries.defaultPolicy("bank-statement-window");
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
