package com.acme.finance.leasing.rightofuse.plan;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseOverrideCodeLengthRule(int maxLength) implements PrimaryRightOfUseOverrideRule {
    @Override
    public List<String> check(PrimaryRightOfUseOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
