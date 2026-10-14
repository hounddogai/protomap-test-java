package com.acme.finance.taxops.provision.request;

import java.util.ArrayList;
import java.util.List;

public record ProvisionRequestCodeLengthRule(int maxLength) implements ProvisionRequestRule {
    @Override
    public List<String> check(ProvisionRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
