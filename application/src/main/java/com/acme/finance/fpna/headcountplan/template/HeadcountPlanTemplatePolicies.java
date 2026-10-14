package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanTemplatePolicies {
    private HeadcountPlanTemplatePolicies() {}

    /** Puts a headcount plan template code in its canonical HPT- form. */
    public static String normalizeHeadcountPlanTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("HPT-")) {
            return clean;
        }
        return String.format("HPT-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeHeadcountPlanTemplateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String headcountPlanTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
