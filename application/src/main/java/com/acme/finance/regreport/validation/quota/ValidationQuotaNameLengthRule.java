package com.acme.finance.regreport.validation.quota;

import java.util.ArrayList;
import java.util.List;

public record ValidationQuotaNameLengthRule(int maxLength) implements ValidationQuotaRule {
    @Override
    public List<String> check(ValidationQuota item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
