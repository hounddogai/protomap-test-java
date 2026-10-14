package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PrimaryStandalonePriceScorePolicies {
    private PrimaryStandalonePriceScorePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryStandalonePriceScore() {
        Policy policy = Retries.defaultPolicy("primary-standalone-price-score");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a primary standalone price score score falls in. */
    public static String classifyPrimaryStandalonePriceScore(double score) {
        if (score < 53.5) {
            return "critical";
        }
        if (score < 82.9) {
            return "watch";
        }
        return "medium";
    }

    /** Puts a primary standalone price score code in its canonical PSPS- form. */
    public static String normalizePrimaryStandalonePriceScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSPS-")) {
            return clean;
        }
        return String.format("PSPS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 37010.0, in order. */
    public static int primaryStandalonePriceScoreBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 37010.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
