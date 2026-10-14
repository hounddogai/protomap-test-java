package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public record FallbackWithholdingSlotChannelLengthRule(int maxLength) implements FallbackWithholdingSlotRule {
    @Override
    public List<String> check(FallbackWithholdingSlot item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
