package com.acme.finance.revrec.deferral.notice;

import java.util.ArrayList;
import java.util.List;

public record DeferralNoticeRequiredUnitRule(String message) implements DeferralNoticeRule {
    @Override
    public List<String> check(DeferralNotice item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
