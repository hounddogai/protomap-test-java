package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public record CappedCreditLineOverrideRequiredCodeRule(String message) implements CappedCreditLineOverrideRule {
    @Override
    public List<String> check(CappedCreditLineOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
