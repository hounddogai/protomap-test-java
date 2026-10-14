package com.acme.finance.spendctl.spendlimit.preference;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitPreferenceRequiredOwnerIdRule(String message) implements SpendLimitPreferenceRule {
    @Override
    public List<String> check(SpendLimitPreference item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
