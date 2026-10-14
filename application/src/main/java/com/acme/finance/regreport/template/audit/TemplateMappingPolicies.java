package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.numbers.Numbers;

public final class TemplateMappingPolicies {
    private TemplateMappingPolicies() {}

    public static String templateMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int templateMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
