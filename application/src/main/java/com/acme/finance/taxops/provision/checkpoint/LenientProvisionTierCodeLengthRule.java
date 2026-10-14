package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record LenientProvisionTierCodeLengthRule(int maxLength) implements LenientProvisionTierRule {
    @Override
    public List<String> check(LenientProvisionTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
