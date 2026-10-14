package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public record DeferralTemplateRequiredChannelRule(String message) implements DeferralTemplateRule {
    @Override
    public List<String> check(DeferralTemplate item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
