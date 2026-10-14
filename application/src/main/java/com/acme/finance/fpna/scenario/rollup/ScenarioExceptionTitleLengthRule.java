package com.acme.finance.fpna.scenario.rollup;

import java.util.ArrayList;
import java.util.List;

public record ScenarioExceptionTitleLengthRule(int maxLength) implements ScenarioExceptionRule {
    @Override
    public List<String> check(ScenarioException item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
