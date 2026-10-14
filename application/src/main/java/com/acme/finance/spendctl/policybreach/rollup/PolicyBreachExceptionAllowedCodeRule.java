package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PolicyBreachExceptionAllowedCodeRule(List<String> allowed) implements PolicyBreachExceptionRule {
    @Override
    public List<String> check(PolicyBreachException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
