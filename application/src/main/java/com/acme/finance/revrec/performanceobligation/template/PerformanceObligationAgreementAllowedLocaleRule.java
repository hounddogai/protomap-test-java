package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAgreementAllowedLocaleRule(
        List<String> allowed) implements PerformanceObligationAgreementRule {
    @Override
    public List<String> check(PerformanceObligationAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is stale", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
