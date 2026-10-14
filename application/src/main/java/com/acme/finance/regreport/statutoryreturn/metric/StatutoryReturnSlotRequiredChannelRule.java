package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnSlotRequiredChannelRule(String message) implements StatutoryReturnSlotRule {
    @Override
    public List<String> check(StatutoryReturnSlot item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
