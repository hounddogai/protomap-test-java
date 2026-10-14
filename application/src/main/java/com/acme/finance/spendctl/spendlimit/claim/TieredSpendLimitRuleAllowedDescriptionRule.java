package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredSpendLimitRuleAllowedDescriptionRule(List<String> allowed) implements TieredSpendLimitRuleRule {
    @Override
    public List<String> check(TieredSpendLimitRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is below minimum", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
