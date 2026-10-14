package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public record StrictDriverLedgerChannelLengthRule(int maxLength) implements StrictDriverLedgerRule {
    @Override
    public List<String> check(StrictDriverLedger item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
