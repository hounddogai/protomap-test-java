package com.acme.finance.credit.limitbreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachTargetRequiredCounterpartyRule(String message) implements LimitBreachTargetRule {
    @Override
    public List<String> check(LimitBreachTarget item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
