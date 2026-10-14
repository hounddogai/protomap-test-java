package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ProvisionTierTitleLengthRule(int maxLength) implements ProvisionTierRule {
    @Override
    public List<String> check(ProvisionTier item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
