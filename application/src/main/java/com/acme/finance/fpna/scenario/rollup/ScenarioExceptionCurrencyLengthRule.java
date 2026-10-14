package com.acme.finance.fpna.scenario.rollup;

import java.util.ArrayList;
import java.util.List;

public record ScenarioExceptionCurrencyLengthRule(int maxLength) implements ScenarioExceptionRule {
    @Override
    public List<String> check(ScenarioException item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
