package com.acme.finance.cashmgmt.pool.claim;

import java.util.ArrayList;
import java.util.List;

public record RollingPoolDigestCodeLengthRule(int maxLength) implements RollingPoolDigestRule {
    @Override
    public List<String> check(RollingPoolDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
