package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnDigestAttemptsRangeRule(int min, int max) implements StatutoryReturnDigestRule {
    @Override
    public List<String> check(StatutoryReturnDigest item) {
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
