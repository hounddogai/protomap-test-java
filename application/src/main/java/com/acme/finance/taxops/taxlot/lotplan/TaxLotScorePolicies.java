package com.acme.finance.taxops.taxlot.lotplan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotScorePolicies {
    private TaxLotScorePolicies() {}

    /** Puts a tax lot score code in its canonical TLS- form. */
    public static String normalizeTaxLotScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TLS-")) {
            return clean;
        }
        return String.format("TLS-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeTaxLotScoreLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxLotScore() {
        Policy policy = Retries.defaultPolicy("tax-lot-score");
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
}
