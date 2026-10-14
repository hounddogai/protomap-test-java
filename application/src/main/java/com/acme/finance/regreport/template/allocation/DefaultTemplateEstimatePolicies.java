package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultTemplateEstimatePolicies {
    private DefaultTemplateEstimatePolicies() {}

    /** Puts a default template estimate code in its canonical DTE- form. */
    public static String normalizeDefaultTemplateEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DTE-")) {
            return clean;
        }
        return String.format("DTE-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeDefaultTemplateEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int defaultTemplateEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
