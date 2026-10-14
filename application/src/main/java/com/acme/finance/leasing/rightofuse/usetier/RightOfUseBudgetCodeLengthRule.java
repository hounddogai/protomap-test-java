package com.acme.finance.leasing.rightofuse.usetier;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseBudgetCodeLengthRule(int maxLength) implements RightOfUseBudgetRule {
    @Override
    public List<String> check(RightOfUseBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
