package com.acme.finance.cashmgmt.cashposition.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record CashPositionReviewChannelLengthRule(int maxLength) implements CashPositionReviewRule {
    @Override
    public List<String> check(CashPositionReview item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
