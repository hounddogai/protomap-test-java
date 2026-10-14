package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;
import java.util.List;

public record ProvisionPreferenceRequiredChannelRule(String message) implements ProvisionPreferenceRule {
    @Override
    public List<String> check(ProvisionPreference item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
