package com.acme.finance.taxops.provision.digest;

import java.util.ArrayList;
import java.util.List;

public record ProvisionDigestRequiredEntityCodeRule(String message) implements ProvisionDigestRule {
    @Override
    public List<String> check(ProvisionDigest item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
