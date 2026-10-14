package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalCapitalCallTemplatePolicies {
    private SeasonalCapitalCallTemplatePolicies() {}

    public static List<String> mergeSeasonalCapitalCallTemplateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a seasonal capital call template code in its canonical SCCT- form. */
    public static String normalizeSeasonalCapitalCallTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCCT-")) {
            return clean;
        }
        return String.format("SCCT-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalCapitalCallTemplate() {
        Policy policy = Retries.defaultPolicy("seasonal-capital-call-template");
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
