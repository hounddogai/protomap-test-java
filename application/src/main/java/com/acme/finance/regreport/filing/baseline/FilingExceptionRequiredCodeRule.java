package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public record FilingExceptionRequiredCodeRule(String message) implements FilingExceptionRule {
    @Override
    public List<String> check(FilingException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
