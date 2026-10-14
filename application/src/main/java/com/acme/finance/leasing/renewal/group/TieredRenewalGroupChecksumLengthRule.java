package com.acme.finance.leasing.renewal.group;

import java.util.ArrayList;
import java.util.List;

public record TieredRenewalGroupChecksumLengthRule(int maxLength) implements TieredRenewalGroupRule {
    @Override
    public List<String> check(TieredRenewalGroup item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
