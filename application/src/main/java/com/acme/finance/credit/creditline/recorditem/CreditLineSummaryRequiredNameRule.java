package com.acme.finance.credit.creditline.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CreditLineSummaryRequiredNameRule(String message) implements CreditLineSummaryRule {
    @Override
    public List<String> check(CreditLineSummary item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
