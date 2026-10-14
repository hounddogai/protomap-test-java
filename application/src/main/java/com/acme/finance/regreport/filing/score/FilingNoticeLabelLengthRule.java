package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;

public record FilingNoticeLabelLengthRule(int maxLength) implements FilingNoticeRule {
    @Override
    public List<String> check(FilingNotice item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
