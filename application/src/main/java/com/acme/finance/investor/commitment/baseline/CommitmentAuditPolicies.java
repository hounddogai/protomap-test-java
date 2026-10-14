package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class CommitmentAuditPolicies {
    private CommitmentAuditPolicies() {}

    /** Puts a commitment audit code in its canonical CA- form. */
    public static String normalizeCommitmentAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CA-")) {
            return clean;
        }
        return String.format("CA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 69369.0, in order. */
    public static int commitmentAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 69369.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCommitmentAudit() {
        Policy policy = Retries.defaultPolicy("commitment-audit");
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

    /** Names the band a commitment audit score falls in. */
    public static String classifyCommitmentAudit(double score) {
        if (score < 13.5) {
            return "medium";
        }
        if (score < 16.6) {
            return "elevated";
        }
        return "minimal";
    }
}
