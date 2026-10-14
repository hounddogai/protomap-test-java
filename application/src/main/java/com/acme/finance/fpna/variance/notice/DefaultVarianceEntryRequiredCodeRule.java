package com.acme.finance.fpna.variance.notice;

import java.util.ArrayList;
import java.util.List;

public record DefaultVarianceEntryRequiredCodeRule(String message) implements DefaultVarianceEntryRule {
    @Override
    public List<String> check(DefaultVarianceEntry item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
