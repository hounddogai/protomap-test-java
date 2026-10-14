package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;

public record BatchedRatingBatchRequiredChannelRule(String message) implements BatchedRatingBatchRule {
    @Override
    public List<String> check(BatchedRatingBatch item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
