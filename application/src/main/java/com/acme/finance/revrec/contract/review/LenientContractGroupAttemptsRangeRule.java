package com.acme.finance.revrec.contract.review;

import java.util.ArrayList;
import java.util.List;

public record LenientContractGroupAttemptsRangeRule(int min, int max) implements LenientContractGroupRule {
    @Override
    public List<String> check(LenientContractGroup item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
