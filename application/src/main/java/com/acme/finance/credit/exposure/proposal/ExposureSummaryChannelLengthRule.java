package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.List;

public record ExposureSummaryChannelLengthRule(int maxLength) implements ExposureSummaryRule {
    @Override
    public List<String> check(ExposureSummary item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
