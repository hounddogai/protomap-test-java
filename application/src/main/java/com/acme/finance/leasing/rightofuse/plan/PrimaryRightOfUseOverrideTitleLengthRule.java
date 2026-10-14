package com.acme.finance.leasing.rightofuse.plan;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseOverrideTitleLengthRule(int maxLength) implements PrimaryRightOfUseOverrideRule {
    @Override
    public List<String> check(PrimaryRightOfUseOverride item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
