package com.acme.finance.regreport.validation.target;

import java.util.ArrayList;
import java.util.List;

public record ValidationVarianceRequiredCodeRule(String message) implements ValidationVarianceRule {
    @Override
    public List<String> check(ValidationVariance item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
