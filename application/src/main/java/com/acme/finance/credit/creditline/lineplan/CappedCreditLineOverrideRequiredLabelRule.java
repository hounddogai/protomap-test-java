package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public record CappedCreditLineOverrideRequiredLabelRule(String message) implements CappedCreditLineOverrideRule {
    @Override
    public List<String> check(CappedCreditLineOverride item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
