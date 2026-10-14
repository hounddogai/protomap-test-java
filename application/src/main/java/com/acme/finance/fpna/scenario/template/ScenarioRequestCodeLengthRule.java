package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.List;

public record ScenarioRequestCodeLengthRule(int maxLength) implements ScenarioRequestRule {
    @Override
    public List<String> check(ScenarioRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
