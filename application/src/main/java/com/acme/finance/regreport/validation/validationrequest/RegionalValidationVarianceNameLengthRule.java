package com.acme.finance.regreport.validation.validationrequest;

import java.util.ArrayList;
import java.util.List;

public record RegionalValidationVarianceNameLengthRule(int maxLength) implements RegionalValidationVarianceRule {
    @Override
    public List<String> check(RegionalValidationVariance item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
