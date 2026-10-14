package com.acme.finance.spendctl.purchasecard.plan;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardPlanInterestRateRangeRule(double min, double max) implements PurchaseCardPlanRule {
    @Override
    public List<String> check(PurchaseCardPlan item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
