package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineSegmentCodeLengthRule(int maxLength) implements WeightedCreditLineSegmentRule {
    @Override
    public List<String> check(WeightedCreditLineSegment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
