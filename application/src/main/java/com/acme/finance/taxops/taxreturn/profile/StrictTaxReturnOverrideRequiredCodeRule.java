package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxReturnOverrideRequiredCodeRule(String message) implements StrictTaxReturnOverrideRule {
    @Override
    public List<String> check(StrictTaxReturnOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
