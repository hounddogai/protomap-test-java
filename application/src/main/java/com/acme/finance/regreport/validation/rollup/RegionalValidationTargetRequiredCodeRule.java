package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record RegionalValidationTargetRequiredCodeRule(String message) implements RegionalValidationTargetRule {
    @Override
    public List<String> check(RegionalValidationTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
