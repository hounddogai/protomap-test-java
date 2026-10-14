package com.acme.finance.regreport.filing.profile;

import java.util.ArrayList;
import java.util.List;

public record ManualFilingTierRequiredChannelRule(String message) implements ManualFilingTierRule {
    @Override
    public List<String> check(ManualFilingTier item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
