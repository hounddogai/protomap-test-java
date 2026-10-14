package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BillingBudgetAllowedCodeRule(List<String> allowed) implements BillingBudgetRule {
    @Override
    public List<String> check(BillingBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
