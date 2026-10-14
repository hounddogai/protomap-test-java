package com.acme.finance.credit.covenant.agreement;

import java.util.ArrayList;
import java.util.List;

public record FallbackCovenantRecordChannelLengthRule(int maxLength) implements FallbackCovenantRecordRule {
    @Override
    public List<String> check(FallbackCovenantRecord item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
