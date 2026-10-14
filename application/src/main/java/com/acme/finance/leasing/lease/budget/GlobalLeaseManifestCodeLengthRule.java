package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseManifestCodeLengthRule(int maxLength) implements GlobalLeaseManifestRule {
    @Override
    public List<String> check(GlobalLeaseManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
