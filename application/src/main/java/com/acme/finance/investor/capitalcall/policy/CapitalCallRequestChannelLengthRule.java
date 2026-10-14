package com.acme.finance.investor.capitalcall.policy;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallRequestChannelLengthRule(int maxLength) implements CapitalCallRequestRule {
    @Override
    public List<String> check(CapitalCallRequest item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
