package com.acme.finance.regreport.validation.request;

import java.util.ArrayList;
import java.util.List;

public record ValidationRequestDescriptionLengthRule(int maxLength) implements ValidationRequestRule {
    @Override
    public List<String> check(ValidationRequest item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
