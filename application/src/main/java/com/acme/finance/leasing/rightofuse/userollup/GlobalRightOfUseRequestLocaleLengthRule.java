package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalRightOfUseRequestLocaleLengthRule(int maxLength) implements GlobalRightOfUseRequestRule {
    @Override
    public List<String> check(GlobalRightOfUseRequest item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
