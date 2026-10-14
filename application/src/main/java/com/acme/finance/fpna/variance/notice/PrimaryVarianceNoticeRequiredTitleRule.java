package com.acme.finance.fpna.variance.notice;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVarianceNoticeRequiredTitleRule(String message) implements PrimaryVarianceNoticeRule {
    @Override
    public List<String> check(PrimaryVarianceNotice item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
