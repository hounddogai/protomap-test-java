package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePolicyBreachWindowChannelLengthRule(int maxLength) implements AdaptivePolicyBreachWindowRule {
    @Override
    public List<String> check(AdaptivePolicyBreachWindow item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
