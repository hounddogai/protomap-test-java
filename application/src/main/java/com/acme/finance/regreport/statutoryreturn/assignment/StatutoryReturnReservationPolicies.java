package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnReservationPolicies {
    private StatutoryReturnReservationPolicies() {}

    public static List<String> mergeStatutoryReturnReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a statutory return reservation code in its canonical SRR- form. */
    public static String normalizeStatutoryReturnReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRR-")) {
            return clean;
        }
        return String.format("SRR-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStatutoryReturnReservation() {
        Policy policy = Retries.defaultPolicy("statutory-return-reservation");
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

    /** Names the band a statutory return reservation score falls in. */
    public static String classifyStatutoryReturnReservation(double score) {
        if (score < 5.1) {
            return "medium";
        }
        if (score < 42.7) {
            return "minimal";
        }
        return "high";
    }
}
