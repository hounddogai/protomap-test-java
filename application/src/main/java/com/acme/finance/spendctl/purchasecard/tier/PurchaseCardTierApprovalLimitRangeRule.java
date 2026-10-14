package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardTierApprovalLimitRangeRule(double min, double max) implements PurchaseCardTierRule {
    @Override
    public List<String> check(PurchaseCardTier item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
