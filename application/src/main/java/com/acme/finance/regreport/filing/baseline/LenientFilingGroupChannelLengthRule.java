package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public record LenientFilingGroupChannelLengthRule(int maxLength) implements LenientFilingGroupRule {
    @Override
    public List<String> check(LenientFilingGroup item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
