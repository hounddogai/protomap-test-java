package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LimitBreachPolicyAllowedEntityCodeRule(List<String> allowed) implements LimitBreachPolicyRule {
    @Override
    public List<String> check(LimitBreachPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is expired", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
