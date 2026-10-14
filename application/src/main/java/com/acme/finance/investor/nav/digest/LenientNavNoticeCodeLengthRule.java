package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public record LenientNavNoticeCodeLengthRule(int maxLength) implements LenientNavNoticeRule {
    @Override
    public List<String> check(LenientNavNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
