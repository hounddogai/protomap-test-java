package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LegacyStatutoryReturnScorePolicies {
    private LegacyStatutoryReturnScorePolicies() {}

    /** Puts a legacy statutory return score code in its canonical LSRS- form. */
    public static String normalizeLegacyStatutoryReturnScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LSRS-")) {
            return clean;
        }
        return String.format("LSRS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyStatutoryReturnScore() {
        Policy policy = Retries.defaultPolicy("legacy-statutory-return-score");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a legacy statutory return score score falls in. */
    public static String classifyLegacyStatutoryReturnScore(double score) {
        if (score < 44.1) {
            return "high";
        }
        if (score < 46.4) {
            return "elevated";
        }
        return "minimal";
    }
}
