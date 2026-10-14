package com.acme.finance.investor.commitment.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CommitmentSnapshotPolicies {
    private CommitmentSnapshotPolicies() {}

    public static String commitmentSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a commitment snapshot code in its canonical CS- form. */
    public static String normalizeCommitmentSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CS-")) {
            return clean;
        }
        return String.format("CS-%s", clean.replace(" ", "-"));
    }

    public static int commitmentSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
