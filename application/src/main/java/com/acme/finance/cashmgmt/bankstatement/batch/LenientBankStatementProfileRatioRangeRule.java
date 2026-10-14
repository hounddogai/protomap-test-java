package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientBankStatementProfileRatioRangeRule(
        double min,
        double max) implements LenientBankStatementProfileRule {
    @Override
    public List<String> check(LenientBankStatementProfile item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
