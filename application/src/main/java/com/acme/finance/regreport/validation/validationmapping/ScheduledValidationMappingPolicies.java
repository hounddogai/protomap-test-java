package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledValidationMappingPolicies {
    private ScheduledValidationMappingPolicies() {}

    /** Puts a scheduled validation mapping code in its canonical SVM- form. */
    public static String normalizeScheduledValidationMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SVM-")) {
            return clean;
        }
        return String.format("SVM-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeScheduledValidationMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledValidationMapping() {
        Policy policy = Retries.defaultPolicy("scheduled-validation-mapping");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
