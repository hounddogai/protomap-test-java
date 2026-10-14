package com.acme.finance.regreport.validation.request;

import java.util.ArrayList;
import java.util.List;

public record ValidationRequestRequiredTitleRule(String message) implements ValidationRequestRule {
    @Override
    public List<String> check(ValidationRequest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
