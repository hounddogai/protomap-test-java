package com.acme.finance.regreport.statutoryreturn.notice;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnNoticeNameLengthRule(int maxLength) implements StatutoryReturnNoticeRule {
    @Override
    public List<String> check(StatutoryReturnNotice item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
