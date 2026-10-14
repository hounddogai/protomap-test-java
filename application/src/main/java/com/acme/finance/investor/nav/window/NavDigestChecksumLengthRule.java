package com.acme.finance.investor.nav.window;

import java.util.ArrayList;
import java.util.List;

public record NavDigestChecksumLengthRule(int maxLength) implements NavDigestRule {
    @Override
    public List<String> check(NavDigest item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
