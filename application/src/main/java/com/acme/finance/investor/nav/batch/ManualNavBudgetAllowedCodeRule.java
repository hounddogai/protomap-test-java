package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualNavBudgetAllowedCodeRule(List<String> allowed) implements ManualNavBudgetRule {
    @Override
    public List<String> check(ManualNavBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
