package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record FilingBaselineRequiredCodeRule(String message) implements FilingBaselineRule {
    @Override
    public List<String> check(FilingBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
