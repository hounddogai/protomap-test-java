package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public record DeferralTemplateChannelLengthRule(int maxLength) implements DeferralTemplateRule {
    @Override
    public List<String> check(DeferralTemplate item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
