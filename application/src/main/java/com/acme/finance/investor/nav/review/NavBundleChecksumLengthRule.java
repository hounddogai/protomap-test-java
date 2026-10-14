package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public record NavBundleChecksumLengthRule(int maxLength) implements NavBundleRule {
    @Override
    public List<String> check(NavBundle item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
