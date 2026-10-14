package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;

public record AmortizationGroupRequiredTitleRule(String message) implements AmortizationGroupRule {
    @Override
    public List<String> check(AmortizationGroup item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
