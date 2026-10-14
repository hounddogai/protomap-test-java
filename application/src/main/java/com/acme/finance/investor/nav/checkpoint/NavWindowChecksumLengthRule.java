package com.acme.finance.investor.nav.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record NavWindowChecksumLengthRule(int maxLength) implements NavWindowRule {
    @Override
    public List<String> check(NavWindow item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
