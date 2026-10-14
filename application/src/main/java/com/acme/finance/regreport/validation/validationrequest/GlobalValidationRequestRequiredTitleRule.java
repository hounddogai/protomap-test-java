package com.acme.finance.regreport.validation.validationrequest;

import java.util.ArrayList;
import java.util.List;

public record GlobalValidationRequestRequiredTitleRule(String message) implements GlobalValidationRequestRule {
    @Override
    public List<String> check(GlobalValidationRequest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
