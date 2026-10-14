package com.acme.finance.regreport.validation.validationrequest;

import java.util.ArrayList;
import java.util.List;

public record GlobalValidationRequestRequiredCostCenterRule(String message) implements GlobalValidationRequestRule {
    @Override
    public List<String> check(GlobalValidationRequest item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
