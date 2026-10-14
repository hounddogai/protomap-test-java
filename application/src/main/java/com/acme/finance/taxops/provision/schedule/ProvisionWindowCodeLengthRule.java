package com.acme.finance.taxops.provision.schedule;

import java.util.ArrayList;
import java.util.List;

public record ProvisionWindowCodeLengthRule(int maxLength) implements ProvisionWindowRule {
    @Override
    public List<String> check(ProvisionWindow item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
