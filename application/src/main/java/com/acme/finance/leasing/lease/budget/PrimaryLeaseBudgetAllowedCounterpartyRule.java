package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryLeaseBudgetAllowedCounterpartyRule(List<String> allowed) implements PrimaryLeaseBudgetRule {
    @Override
    public List<String> check(PrimaryLeaseBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is duplicated", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
