package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPolicyBreachOverrideChannelLengthRule(int maxLength) implements PrimaryPolicyBreachOverrideRule {
    @Override
    public List<String> check(PrimaryPolicyBreachOverride item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
