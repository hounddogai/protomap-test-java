package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;

public record LeaseDigestRequiredChecksumRule(String message) implements LeaseDigestRule {
    @Override
    public List<String> check(LeaseDigest item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
