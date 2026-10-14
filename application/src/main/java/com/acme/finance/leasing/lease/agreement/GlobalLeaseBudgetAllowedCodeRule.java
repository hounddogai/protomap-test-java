package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseBudgetAllowedCodeRule(List<String> allowed) implements GlobalLeaseBudgetRule {
    @Override
    public List<String> check(GlobalLeaseBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
