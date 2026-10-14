package com.acme.finance.credit.creditline.notice;

import java.util.ArrayList;
import java.util.List;

public record CreditLineAdjustmentDescriptionLengthRule(int maxLength) implements CreditLineAdjustmentRule {
    @Override
    public List<String> check(CreditLineAdjustment item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
