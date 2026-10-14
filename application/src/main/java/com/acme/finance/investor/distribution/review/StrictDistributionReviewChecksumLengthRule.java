package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.List;

public record StrictDistributionReviewChecksumLengthRule(int maxLength) implements StrictDistributionReviewRule {
    @Override
    public List<String> check(StrictDistributionReview item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
