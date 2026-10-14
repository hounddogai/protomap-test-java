package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.List;

public record TieredCapitalCallDigestRequiredChannelRule(String message) implements TieredCapitalCallDigestRule {
    @Override
    public List<String> check(TieredCapitalCallDigest item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
