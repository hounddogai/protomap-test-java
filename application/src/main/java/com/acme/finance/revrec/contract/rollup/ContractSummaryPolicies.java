package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ContractSummaryPolicies {
    private ContractSummaryPolicies() {}

    public static int contractSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeContractSummary() {
        Policy policy = Retries.defaultPolicy("contract-summary");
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

    public static String contractSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a contract summary code in its canonical CS- form. */
    public static String normalizeContractSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CS-")) {
            return clean;
        }
        return String.format("CS-%s", clean.replace(" ", "-"));
    }
}
