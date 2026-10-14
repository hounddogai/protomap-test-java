package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.List;

public record CappedNexusProfileCodeLengthRule(int maxLength) implements CappedNexusProfileRule {
    @Override
    public List<String> check(CappedNexusProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
