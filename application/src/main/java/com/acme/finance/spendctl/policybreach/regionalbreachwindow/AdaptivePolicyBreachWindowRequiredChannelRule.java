package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePolicyBreachWindowRequiredChannelRule(String message) implements AdaptivePolicyBreachWindowRule {
    @Override
    public List<String> check(AdaptivePolicyBreachWindow item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
