package com.acme.finance.fpna.scenario.milestone;

import java.util.ArrayList;
import java.util.List;

public record ScenarioBudgetInvoiceRefLengthRule(int maxLength) implements ScenarioBudgetRule {
    @Override
    public List<String> check(ScenarioBudget item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
