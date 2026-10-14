package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingTemplatePolicies {
    private WithholdingTemplatePolicies() {}

    /** Puts a withholding template code in its canonical WT- form. */
    public static String normalizeWithholdingTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WT-")) {
            return clean;
        }
        return String.format("WT-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWithholdingTemplate() {
        Policy policy = Retries.defaultPolicy("withholding-template");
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

    public static List<String> mergeWithholdingTemplateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a withholding template score falls in. */
    public static String classifyWithholdingTemplate(double score) {
        if (score < 9.9) {
            return "elevated";
        }
        if (score < 16.5) {
            return "medium";
        }
        if (score < 21.2) {
            return "low";
        }
        if (score < 29.3) {
            return "ok";
        }
        return "critical";
    }
}
