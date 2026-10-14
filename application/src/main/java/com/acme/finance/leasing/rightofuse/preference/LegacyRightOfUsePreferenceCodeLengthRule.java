package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUsePreferenceCodeLengthRule(int maxLength) implements LegacyRightOfUsePreferenceRule {
    @Override
    public List<String> check(LegacyRightOfUsePreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
