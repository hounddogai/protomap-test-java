package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;

public record LeaseBaselineChecksumLengthRule(int maxLength) implements LeaseBaselineRule {
    @Override
    public List<String> check(LeaseBaseline item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
