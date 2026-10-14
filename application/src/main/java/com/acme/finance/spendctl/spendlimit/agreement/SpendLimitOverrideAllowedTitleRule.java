package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SpendLimitOverrideAllowedTitleRule(List<String> allowed) implements SpendLimitOverrideRule {
    @Override
    public List<String> check(SpendLimitOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is blocked", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
