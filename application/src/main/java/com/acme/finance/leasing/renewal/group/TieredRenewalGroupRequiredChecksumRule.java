package com.acme.finance.leasing.renewal.group;

import java.util.ArrayList;
import java.util.List;

public record TieredRenewalGroupRequiredChecksumRule(String message) implements TieredRenewalGroupRule {
    @Override
    public List<String> check(TieredRenewalGroup item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
