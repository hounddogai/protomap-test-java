package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RegionalScenarioProposalPolicies {
    private RegionalScenarioProposalPolicies() {}

    public static double regionalScenarioProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.42;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalScenarioProposal() {
        Policy policy = Retries.defaultPolicy("regional-scenario-proposal");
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

    /** Names the band a regional scenario proposal score falls in. */
    public static String classifyRegionalScenarioProposal(double score) {
        if (score < 25.3) {
            return "ok";
        }
        if (score < 72.6) {
            return "elevated";
        }
        if (score < 93.6) {
            return "watch";
        }
        return "high";
    }

    /** Puts a regional scenario proposal code in its canonical RSP- form. */
    public static String normalizeRegionalScenarioProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RSP-")) {
            return clean;
        }
        return String.format("RSP-%s", clean.replace(" ", "-"));
    }
}
