package com.acme.finance.credit.exposure.threshold;

import java.util.ArrayList;
import java.util.List;

public record ExposureNoticeTitleLengthRule(int maxLength) implements ExposureNoticeRule {
    @Override
    public List<String> check(ExposureNotice item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
