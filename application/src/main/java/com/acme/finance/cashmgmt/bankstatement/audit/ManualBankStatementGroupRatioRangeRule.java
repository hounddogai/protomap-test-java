package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public record ManualBankStatementGroupRatioRangeRule(double min, double max) implements ManualBankStatementGroupRule {
    @Override
    public List<String> check(ManualBankStatementGroup item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
