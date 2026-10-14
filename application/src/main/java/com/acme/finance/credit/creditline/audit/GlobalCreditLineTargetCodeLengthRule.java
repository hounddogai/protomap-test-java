package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalCreditLineTargetCodeLengthRule(int maxLength) implements GlobalCreditLineTargetRule {
    @Override
    public List<String> check(GlobalCreditLineTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
