package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationManifestCodeLengthRule(int maxLength) implements PerformanceObligationManifestRule {
    @Override
    public List<String> check(PerformanceObligationManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
