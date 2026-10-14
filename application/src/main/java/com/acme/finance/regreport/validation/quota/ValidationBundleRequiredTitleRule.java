package com.acme.finance.regreport.validation.quota;

import java.util.ArrayList;
import java.util.List;

public record ValidationBundleRequiredTitleRule(String message) implements ValidationBundleRule {
    @Override
    public List<String> check(ValidationBundle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
