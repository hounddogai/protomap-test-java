package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class SeasonalCovenantNoticePolicies {
    private SeasonalCovenantNoticePolicies() {}

    /** Puts a seasonal covenant notice code in its canonical SCN- form. */
    public static String normalizeSeasonalCovenantNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCN-")) {
            return clean;
        }
        return String.format("SCN-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalCovenantNotice() {
        Policy policy = Retries.defaultPolicy("seasonal-covenant-notice");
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

    public static int seasonalCovenantNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static String seasonalCovenantNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
