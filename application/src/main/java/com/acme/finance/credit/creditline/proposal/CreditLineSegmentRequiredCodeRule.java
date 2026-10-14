package com.acme.finance.credit.creditline.proposal;

import java.util.ArrayList;
import java.util.List;

public record CreditLineSegmentRequiredCodeRule(String message) implements CreditLineSegmentRule {
    @Override
    public List<String> check(CreditLineSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
