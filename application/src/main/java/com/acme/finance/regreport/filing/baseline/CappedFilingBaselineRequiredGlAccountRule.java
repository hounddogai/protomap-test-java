package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public record CappedFilingBaselineRequiredGlAccountRule(String message) implements CappedFilingBaselineRule {
    @Override
    public List<String> check(CappedFilingBaseline item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
