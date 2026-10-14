package com.acme.finance.taxops.nexus.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record BatchedNexusProfileCodeLengthRule(int maxLength) implements BatchedNexusProfileRule {
    @Override
    public List<String> check(BatchedNexusProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
