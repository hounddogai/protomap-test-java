package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUsePreferenceRequiredNameRule(String message) implements LegacyRightOfUsePreferenceRule {
    @Override
    public List<String> check(LegacyRightOfUsePreference item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
