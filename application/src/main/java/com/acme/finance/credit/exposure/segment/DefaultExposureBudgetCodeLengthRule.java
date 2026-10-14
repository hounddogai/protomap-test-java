package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public record DefaultExposureBudgetCodeLengthRule(int maxLength) implements DefaultExposureBudgetRule {
    @Override
    public List<String> check(DefaultExposureBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
