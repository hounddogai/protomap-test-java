package com.acme.finance.taxops.provision.request;

import java.util.ArrayList;
import java.util.List;

public record ProvisionRequestDescriptionLengthRule(int maxLength) implements ProvisionRequestRule {
    @Override
    public List<String> check(ProvisionRequest item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
