package com.acme.finance.fpna.variance.notice;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVarianceNoticeSourceLengthRule(int maxLength) implements PrimaryVarianceNoticeRule {
    @Override
    public List<String> check(PrimaryVarianceNotice item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
