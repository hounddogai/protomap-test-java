package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualFilingTierAllowedChannelRule(List<String> allowed) implements ManualFilingTierRule {
    @Override
    public List<String> check(ManualFilingTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is blocked", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
