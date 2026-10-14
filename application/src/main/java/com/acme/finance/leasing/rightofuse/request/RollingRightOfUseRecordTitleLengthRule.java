package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public record RollingRightOfUseRecordTitleLengthRule(int maxLength) implements RollingRightOfUseRecordRule {
    @Override
    public List<String> check(RollingRightOfUseRecord item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
