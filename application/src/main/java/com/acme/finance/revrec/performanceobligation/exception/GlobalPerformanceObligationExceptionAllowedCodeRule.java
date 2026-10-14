package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalPerformanceObligationExceptionAllowedCodeRule(
        List<String> allowed) implements GlobalPerformanceObligationExceptionRule {
    @Override
    public List<String> check(GlobalPerformanceObligationException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is above maximum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
