package com.acme.finance.leasing.rightofuse.plan;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseOverridePhoneLengthRule(int maxLength) implements PrimaryRightOfUseOverrideRule {
    @Override
    public List<String> check(PrimaryRightOfUseOverride item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
