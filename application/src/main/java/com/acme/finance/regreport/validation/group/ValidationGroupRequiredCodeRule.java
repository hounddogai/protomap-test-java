package com.acme.finance.regreport.validation.group;

import java.util.ArrayList;
import java.util.List;

public record ValidationGroupRequiredCodeRule(String message) implements ValidationGroupRule {
    @Override
    public List<String> check(ValidationGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
