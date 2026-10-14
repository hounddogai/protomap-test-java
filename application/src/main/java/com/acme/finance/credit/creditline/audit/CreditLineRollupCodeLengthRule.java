package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record CreditLineRollupCodeLengthRule(int maxLength) implements CreditLineRollupRule {
    @Override
    public List<String> check(CreditLineRollup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
