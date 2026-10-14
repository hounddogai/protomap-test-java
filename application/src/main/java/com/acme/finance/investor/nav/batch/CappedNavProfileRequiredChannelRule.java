package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record CappedNavProfileRequiredChannelRule(String message) implements CappedNavProfileRule {
    @Override
    public List<String> check(CappedNavProfile item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
