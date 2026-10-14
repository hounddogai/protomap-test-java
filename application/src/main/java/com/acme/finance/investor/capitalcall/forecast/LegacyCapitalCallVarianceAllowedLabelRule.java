package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyCapitalCallVarianceAllowedLabelRule(List<String> allowed) implements LegacyCapitalCallVarianceRule {
    @Override
    public List<String> check(LegacyCapitalCallVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is inconsistent", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
