package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;

public record LegacyCovenantTargetCodeLengthRule(int maxLength) implements LegacyCovenantTargetRule {
    @Override
    public List<String> check(LegacyCovenantTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
