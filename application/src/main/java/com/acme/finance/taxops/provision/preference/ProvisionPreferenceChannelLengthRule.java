package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;
import java.util.List;

public record ProvisionPreferenceChannelLengthRule(int maxLength) implements ProvisionPreferenceRule {
    @Override
    public List<String> check(ProvisionPreference item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
