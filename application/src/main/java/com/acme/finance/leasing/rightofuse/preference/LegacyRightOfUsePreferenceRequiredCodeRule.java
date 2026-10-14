package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUsePreferenceRequiredCodeRule(String message) implements LegacyRightOfUsePreferenceRule {
    @Override
    public List<String> check(LegacyRightOfUsePreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
