package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnEntryAllowedChannelRule(
        List<String> allowed) implements LegacyStatutoryReturnEntryRule {
    @Override
    public List<String> check(LegacyStatutoryReturnEntry item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is blocked", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
