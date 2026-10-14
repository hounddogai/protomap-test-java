package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationPolicyChecksumLengthRule(int maxLength) implements PerformanceObligationPolicyRule {
    @Override
    public List<String> check(PerformanceObligationPolicy item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
