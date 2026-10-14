package com.acme.finance.investor.nav.navdigest;

import java.util.ArrayList;
import java.util.List;

public record StrictNavDigestRequiredCodeRule(String message) implements StrictNavDigestRule {
    @Override
    public List<String> check(StrictNavDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
