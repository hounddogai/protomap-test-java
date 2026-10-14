package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public record PendingWithholdingBaselineCodeLengthRule(int maxLength) implements PendingWithholdingBaselineRule {
    @Override
    public List<String> check(PendingWithholdingBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
