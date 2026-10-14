package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseSummaryRequiredCountryRule(String message) implements RightOfUseSummaryRule {
    @Override
    public List<String> check(RightOfUseSummary item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
