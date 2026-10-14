package com.acme.finance.investor.nav.navdigest;

import java.util.ArrayList;
import java.util.List;

public record StrictNavDigestLabelLengthRule(int maxLength) implements StrictNavDigestRule {
    @Override
    public List<String> check(StrictNavDigest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
