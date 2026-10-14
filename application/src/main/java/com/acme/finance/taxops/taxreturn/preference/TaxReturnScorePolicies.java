package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TaxReturnScorePolicies {
    private TaxReturnScorePolicies() {}

    public static int taxReturnScoreSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static List<String> mergeTaxReturnScoreLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxReturnScore() {
        Policy policy = Retries.defaultPolicy("tax-return-score");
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

    /** Names the band a tax return score score falls in. */
    public static String classifyTaxReturnScore(double score) {
        if (score < 28.4) {
            return "ok";
        }
        if (score < 48.2) {
            return "minimal";
        }
        return "high";
    }
}
