package com.acme.finance.spendctl.policybreach.plan;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachPlanInvoiceRefLengthRule(int maxLength) implements PolicyBreachPlanRule {
    @Override
    public List<String> check(PolicyBreachPlan item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
