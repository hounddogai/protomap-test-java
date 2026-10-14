package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record FilingNoticeChannelLengthRule(int maxLength) implements FilingNoticeRule {
    @Override
    public List<String> check(FilingNotice item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
