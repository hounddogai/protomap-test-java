package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationExceptionAllowedLabelRule(
        List<String> allowed) implements PerformanceObligationExceptionRule {
    @Override
    public List<String> check(PerformanceObligationException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is below minimum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
