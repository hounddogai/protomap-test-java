package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryTemplateNoticePolicies {
    private PrimaryTemplateNoticePolicies() {}

    public static List<String> mergePrimaryTemplateNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a primary template notice code in its canonical PTN- form. */
    public static String normalizePrimaryTemplateNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PTN-")) {
            return clean;
        }
        return String.format("PTN-%s", clean.replace(" ", "-"));
    }

    public static String primaryTemplateNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
