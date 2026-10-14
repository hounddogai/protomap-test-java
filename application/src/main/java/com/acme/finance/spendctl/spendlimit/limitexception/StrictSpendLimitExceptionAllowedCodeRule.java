package com.acme.finance.spendctl.spendlimit.limitexception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictSpendLimitExceptionAllowedCodeRule(List<String> allowed) implements StrictSpendLimitExceptionRule {
    @Override
    public List<String> check(StrictSpendLimitException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
