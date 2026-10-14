package com.acme.finance.investor.commitment.commitmentsnapshot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ScheduledCommitmentSnapshotPolicies {
    private ScheduledCommitmentSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledCommitmentSnapshot() {
        Policy policy = Retries.defaultPolicy("scheduled-commitment-snapshot");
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

    /** Counts how many amounts fit in a budget of 54059.0, in order. */
    public static int scheduledCommitmentSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54059.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a scheduled commitment snapshot code in its canonical SCS- form. */
    public static String normalizeScheduledCommitmentSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCS-")) {
            return clean;
        }
        return String.format("SCS-%s", clean.replace(" ", "-"));
    }

    public static int scheduledCommitmentSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
