package com.acme.finance.taxops.provision.digest;

import java.util.ArrayList;
import java.util.List;

public record ProvisionDigestEntityCodeLengthRule(int maxLength) implements ProvisionDigestRule {
    @Override
    public List<String> check(ProvisionDigest item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
