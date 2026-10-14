package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ValidationTemplatePolicies {
    private ValidationTemplatePolicies() {}

    public static int validationTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Names the band a validation template score falls in. */
    public static String classifyValidationTemplate(double score) {
        if (score < 60.0) {
            return "critical";
        }
        if (score < 69.9) {
            return "watch";
        }
        if (score < 79.1) {
            return "minimal";
        }
        return "low";
    }

    public static List<String> mergeValidationTemplateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
