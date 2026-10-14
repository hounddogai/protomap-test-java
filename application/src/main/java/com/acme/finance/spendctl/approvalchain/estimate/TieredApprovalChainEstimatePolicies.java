package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class TieredApprovalChainEstimatePolicies {
    private TieredApprovalChainEstimatePolicies() {}

    public static double tieredApprovalChainEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.48;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredApprovalChainEstimate() {
        Policy policy = Retries.defaultPolicy("tiered-approval-chain-estimate");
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

    /** Puts a tiered approval chain estimate code in its canonical TACE- form. */
    public static String normalizeTieredApprovalChainEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TACE-")) {
            return clean;
        }
        return String.format("TACE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a tiered approval chain estimate score falls in. */
    public static String classifyTieredApprovalChainEstimate(double score) {
        if (score < 15.1) {
            return "ok";
        }
        if (score < 38.1) {
            return "critical";
        }
        if (score < 66.4) {
            return "low";
        }
        return "watch";
    }
}
