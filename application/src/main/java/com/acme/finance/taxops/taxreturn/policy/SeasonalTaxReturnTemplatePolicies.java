package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalTaxReturnTemplatePolicies {
    private SeasonalTaxReturnTemplatePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalTaxReturnTemplate() {
        Policy policy = Retries.defaultPolicy("seasonal-tax-return-template");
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

    public static List<String> mergeSeasonalTaxReturnTemplateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double seasonalTaxReturnTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.36;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a seasonal tax return template code in its canonical STRT- form. */
    public static String normalizeSeasonalTaxReturnTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("STRT-")) {
            return clean;
        }
        return String.format("STRT-%s", clean.replace(" ", "-"));
    }
}
