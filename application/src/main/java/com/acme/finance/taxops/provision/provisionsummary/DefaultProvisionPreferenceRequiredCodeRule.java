package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;

public record DefaultProvisionPreferenceRequiredCodeRule(String message) implements DefaultProvisionPreferenceRule {
    @Override
    public List<String> check(DefaultProvisionPreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
