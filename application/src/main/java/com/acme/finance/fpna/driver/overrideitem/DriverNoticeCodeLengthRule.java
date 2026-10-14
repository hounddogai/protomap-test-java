package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record DriverNoticeCodeLengthRule(int maxLength) implements DriverNoticeRule {
    @Override
    public List<String> check(DriverNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
