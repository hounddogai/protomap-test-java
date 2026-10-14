package com.acme.finance.revrec.standaloneprice.metric;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StandalonePriceProposalPolicies {
    private StandalonePriceProposalPolicies() {}

    /** Puts a standalone price proposal code in its canonical SPP- form. */
    public static String normalizeStandalonePriceProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPP-")) {
            return clean;
        }
        return String.format("SPP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a standalone price proposal score falls in. */
    public static String classifyStandalonePriceProposal(double score) {
        if (score < 7.0) {
            return "minimal";
        }
        if (score < 95.6) {
            return "watch";
        }
        return "ok";
    }

    public static double standalonePriceProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.51;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStandalonePriceProposal() {
        Policy policy = Retries.defaultPolicy("standalone-price-proposal");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
