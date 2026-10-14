package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public record PendingDriverSummaryCodeLengthRule(int maxLength) implements PendingDriverSummaryRule {
    @Override
    public List<String> check(PendingDriverSummary item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
