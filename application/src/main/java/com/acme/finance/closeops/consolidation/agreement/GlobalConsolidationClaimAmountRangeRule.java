package com.acme.finance.closeops.consolidation.agreement;

import java.util.ArrayList;
import java.util.List;

public record GlobalConsolidationClaimAmountRangeRule(double min, double max) implements GlobalConsolidationClaimRule {
    @Override
    public List<String> check(GlobalConsolidationClaim item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
