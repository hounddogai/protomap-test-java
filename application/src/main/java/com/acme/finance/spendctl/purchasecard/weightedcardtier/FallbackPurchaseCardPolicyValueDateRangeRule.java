package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.List;

public record FallbackPurchaseCardPolicyValueDateRangeRule(int min, int max) implements FallbackPurchaseCardPolicyRule {
    @Override
    public List<String> check(FallbackPurchaseCardPolicy item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
