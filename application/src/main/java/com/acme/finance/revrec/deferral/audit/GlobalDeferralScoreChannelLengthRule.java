package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalDeferralScoreChannelLengthRule(int maxLength) implements GlobalDeferralScoreRule {
    @Override
    public List<String> check(GlobalDeferralScore item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
