package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictCashPositionReservationPolicies {
    private StrictCashPositionReservationPolicies() {}

    public static List<String> mergeStrictCashPositionReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a strict cash position reservation code in its canonical SCPR- form. */
    public static String normalizeStrictCashPositionReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCPR-")) {
            return clean;
        }
        return String.format("SCPR-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictCashPositionReservation() {
        Policy policy = Retries.defaultPolicy("strict-cash-position-reservation");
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
}
