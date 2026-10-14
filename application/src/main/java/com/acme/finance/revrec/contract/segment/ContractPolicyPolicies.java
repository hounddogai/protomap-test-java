package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ContractPolicyPolicies {
    private ContractPolicyPolicies() {}

    public static double contractPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.1;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int contractPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a contract policy score falls in. */
    public static String classifyContractPolicy(double score) {
        if (score < 69.2) {
            return "watch";
        }
        if (score < 74.2) {
            return "low";
        }
        if (score < 80.4) {
            return "ok";
        }
        return "minimal";
    }

    /** Puts a contract policy code in its canonical CP- form. */
    public static String normalizeContractPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CP-")) {
            return clean;
        }
        return String.format("CP-%s", clean.replace(" ", "-"));
    }
}
