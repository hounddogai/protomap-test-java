package com.acme.finance.fpna.driver.request;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverNoticeRequiredPhoneRule(String message) implements GlobalDriverNoticeRule {
    @Override
    public List<String> check(GlobalDriverNotice item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
