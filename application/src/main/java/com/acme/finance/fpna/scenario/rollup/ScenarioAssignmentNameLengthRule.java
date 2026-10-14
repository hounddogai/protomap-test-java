package com.acme.finance.fpna.scenario.rollup;

import java.util.ArrayList;
import java.util.List;

public record ScenarioAssignmentNameLengthRule(int maxLength) implements ScenarioAssignmentRule {
    @Override
    public List<String> check(ScenarioAssignment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
