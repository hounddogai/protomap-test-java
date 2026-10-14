package com.acme.finance.leasing.paymentschedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleReviewChannelLengthRule(int maxLength) implements PaymentScheduleReviewRule {
    @Override
    public List<String> check(PaymentScheduleReview item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
