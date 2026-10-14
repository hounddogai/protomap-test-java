package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalAmortizationBudgetAllowedContactEmailRule(
        List<String> allowed) implements SeasonalAmortizationBudgetRule {
    @Override
    public List<String> check(SeasonalAmortizationBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is duplicated", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
