package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record ScenarioClaimCodeLengthRule(int maxLength) implements ScenarioClaimRule {
    @Override
    public List<String> check(ScenarioClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
