package com.acme.finance.taxops.provision.digest;

import java.util.ArrayList;
import java.util.List;

public record ProvisionDigestRequiredCategoryRule(String message) implements ProvisionDigestRule {
    @Override
    public List<String> check(ProvisionDigest item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
