package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;
import java.util.List;

public record ProvisionPreferenceTitleLengthRule(int maxLength) implements ProvisionPreferenceRule {
    @Override
    public List<String> check(ProvisionPreference item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
