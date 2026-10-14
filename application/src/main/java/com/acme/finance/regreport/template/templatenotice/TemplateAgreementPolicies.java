package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateAgreementPolicies {
    private TemplateAgreementPolicies() {}

    /** Puts a template agreement code in its canonical TA- form. */
    public static String normalizeTemplateAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TA-")) {
            return clean;
        }
        return String.format("TA-%s", clean.replace(" ", "-"));
    }

    public static int templateAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a template agreement score falls in. */
    public static String classifyTemplateAgreement(double score) {
        if (score < 15.7) {
            return "critical";
        }
        if (score < 98.2) {
            return "elevated";
        }
        return "high";
    }

    public static List<String> mergeTemplateAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
