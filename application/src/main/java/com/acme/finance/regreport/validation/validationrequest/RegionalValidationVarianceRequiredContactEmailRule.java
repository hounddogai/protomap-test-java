package com.acme.finance.regreport.validation.validationrequest;

import java.util.ArrayList;
import java.util.List;

public record RegionalValidationVarianceRequiredContactEmailRule(
        String message) implements RegionalValidationVarianceRule {
    @Override
    public List<String> check(RegionalValidationVariance item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
