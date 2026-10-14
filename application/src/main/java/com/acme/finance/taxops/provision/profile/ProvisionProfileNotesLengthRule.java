package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.List;

public record ProvisionProfileNotesLengthRule(int maxLength) implements ProvisionProfileRule {
    @Override
    public List<String> check(ProvisionProfile item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
