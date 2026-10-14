package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BankStatementSchedulePolicies {
    private BankStatementSchedulePolicies() {}

    public static double bankStatementScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.79;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a bank statement schedule code in its canonical BSS- form. */
    public static String normalizeBankStatementScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSS-")) {
            return clean;
        }
        return String.format("BSS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a bank statement schedule score falls in. */
    public static String classifyBankStatementSchedule(double score) {
        if (score < 40.8) {
            return "watch";
        }
        if (score < 78.1) {
            return "medium";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBankStatementSchedule() {
        Policy policy = Retries.defaultPolicy("bank-statement-schedule");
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
}
