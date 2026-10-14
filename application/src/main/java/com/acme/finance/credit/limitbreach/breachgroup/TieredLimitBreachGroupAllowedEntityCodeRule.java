package com.acme.finance.credit.limitbreach.breachgroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredLimitBreachGroupAllowedEntityCodeRule(List<String> allowed) implements TieredLimitBreachGroupRule {
    @Override
    public List<String> check(TieredLimitBreachGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is duplicated", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
