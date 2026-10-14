package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;

public record CovenantRequestRevisionRangeRule(int min, int max) implements CovenantRequestRule {
    @Override
    public List<String> check(CovenantRequest item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
