package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record FallbackCreditLineProfileRequiredLabelRule(String message) implements FallbackCreditLineProfileRule {
    @Override
    public List<String> check(FallbackCreditLineProfile item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
