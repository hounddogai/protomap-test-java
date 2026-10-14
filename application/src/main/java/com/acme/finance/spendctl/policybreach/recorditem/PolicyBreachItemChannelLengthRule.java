package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachItemChannelLengthRule(int maxLength) implements PolicyBreachItemRule {
    @Override
    public List<String> check(PolicyBreachItem item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
