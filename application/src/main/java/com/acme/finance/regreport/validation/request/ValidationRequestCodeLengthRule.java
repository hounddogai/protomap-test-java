package com.acme.finance.regreport.validation.request;

import java.util.ArrayList;
import java.util.List;

public record ValidationRequestCodeLengthRule(int maxLength) implements ValidationRequestRule {
    @Override
    public List<String> check(ValidationRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
