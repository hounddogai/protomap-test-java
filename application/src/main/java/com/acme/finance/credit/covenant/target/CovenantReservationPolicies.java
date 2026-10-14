package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantReservationPolicies {
    private CovenantReservationPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCovenantReservation() {
        Policy policy = Retries.defaultPolicy("covenant-reservation");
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

    public static double covenantReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a covenant reservation code in its canonical CR- form. */
    public static String normalizeCovenantReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CR-")) {
            return clean;
        }
        return String.format("CR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeCovenantReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
