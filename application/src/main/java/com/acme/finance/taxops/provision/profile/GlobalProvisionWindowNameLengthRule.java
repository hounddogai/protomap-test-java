package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.List;

public record GlobalProvisionWindowNameLengthRule(int maxLength) implements GlobalProvisionWindowRule {
    @Override
    public List<String> check(GlobalProvisionWindow item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
