package com.acme.finance.regreport.validation.group;

import java.util.ArrayList;
import java.util.List;

public record ValidationGroupNameLengthRule(int maxLength) implements ValidationGroupRule {
    @Override
    public List<String> check(ValidationGroup item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
