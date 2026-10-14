package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverExceptionTitleLengthRule(int maxLength) implements GlobalDriverExceptionRule {
    @Override
    public List<String> check(GlobalDriverException item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
