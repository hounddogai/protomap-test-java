package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ProvisionBudgetAllowedSummaryRule(List<String> allowed) implements ProvisionBudgetRule {
    @Override
    public List<String> check(ProvisionBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is duplicated", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
