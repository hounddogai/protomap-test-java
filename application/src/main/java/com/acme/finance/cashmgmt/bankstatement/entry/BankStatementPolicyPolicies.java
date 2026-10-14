package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BankStatementPolicyPolicies {
    private BankStatementPolicyPolicies() {}

    public static String bankStatementPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBankStatementPolicy() {
        Policy policy = Retries.defaultPolicy("bank-statement-policy");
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

    /** Names the band a bank statement policy score falls in. */
    public static String classifyBankStatementPolicy(double score) {
        if (score < 2.0) {
            return "ok";
        }
        if (score < 77.9) {
            return "minimal";
        }
        return "elevated";
    }

    /** Puts a bank statement policy code in its canonical BSP- form. */
    public static String normalizeBankStatementPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSP-")) {
            return clean;
        }
        return String.format("BSP-%s", clean.replace(" ", "-"));
    }
}
