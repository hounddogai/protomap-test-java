package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnSlotChannelLengthRule(int maxLength) implements StatutoryReturnSlotRule {
    @Override
    public List<String> check(StatutoryReturnSlot item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
