package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUsePreferenceNameLengthRule(int maxLength) implements LegacyRightOfUsePreferenceRule {
    @Override
    public List<String> check(LegacyRightOfUsePreference item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
