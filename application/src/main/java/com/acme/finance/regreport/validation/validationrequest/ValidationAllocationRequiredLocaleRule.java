package com.acme.finance.regreport.validation.validationrequest;

import java.util.ArrayList;
import java.util.List;

public record ValidationAllocationRequiredLocaleRule(String message) implements ValidationAllocationRule {
    @Override
    public List<String> check(ValidationAllocation item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
