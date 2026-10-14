package com.acme.finance.credit.covenant.covenanttarget;

import java.util.ArrayList;
import java.util.List;

public record BatchedCovenantTargetCodeLengthRule(int maxLength) implements BatchedCovenantTargetRule {
    @Override
    public List<String> check(BatchedCovenantTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
