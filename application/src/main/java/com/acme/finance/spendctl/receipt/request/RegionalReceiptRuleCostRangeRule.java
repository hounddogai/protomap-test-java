package com.acme.finance.spendctl.receipt.request;

import java.util.ArrayList;
import java.util.List;

public record RegionalReceiptRuleCostRangeRule(double min, double max) implements RegionalReceiptRuleRule {
    @Override
    public List<String> check(RegionalReceiptRule item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
