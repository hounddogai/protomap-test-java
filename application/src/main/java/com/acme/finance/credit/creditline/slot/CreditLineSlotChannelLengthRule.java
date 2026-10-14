package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public record CreditLineSlotChannelLengthRule(int maxLength) implements CreditLineSlotRule {
    @Override
    public List<String> check(CreditLineSlot item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
