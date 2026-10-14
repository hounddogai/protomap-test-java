package com.acme.finance.fpna.variance.notice;

import java.util.ArrayList;
import java.util.List;

public record DefaultVarianceEntryRequiredTitleRule(String message) implements DefaultVarianceEntryRule {
    @Override
    public List<String> check(DefaultVarianceEntry item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
