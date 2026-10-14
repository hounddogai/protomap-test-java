package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public record LenientNavNoticeRequiredEntityCodeRule(String message) implements LenientNavNoticeRule {
    @Override
    public List<String> check(LenientNavNotice item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
