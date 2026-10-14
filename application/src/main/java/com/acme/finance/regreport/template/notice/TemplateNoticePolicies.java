package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateNoticePolicies {
    private TemplateNoticePolicies() {}

    /** Puts a template notice code in its canonical TN- form. */
    public static String normalizeTemplateNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TN-")) {
            return clean;
        }
        return String.format("TN-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeTemplateNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
