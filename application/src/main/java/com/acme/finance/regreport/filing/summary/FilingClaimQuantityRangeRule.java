package com.acme.finance.regreport.filing.summary;

import java.util.ArrayList;
import java.util.List;

public record FilingClaimQuantityRangeRule(int min, int max) implements FilingClaimRule {
    @Override
    public List<String> check(FilingClaim item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
