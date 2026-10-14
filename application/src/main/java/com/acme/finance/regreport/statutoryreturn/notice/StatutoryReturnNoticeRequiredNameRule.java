package com.acme.finance.regreport.statutoryreturn.notice;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnNoticeRequiredNameRule(String message) implements StatutoryReturnNoticeRule {
    @Override
    public List<String> check(StatutoryReturnNotice item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
