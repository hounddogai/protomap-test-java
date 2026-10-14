package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralRecordRequiredCodeRule(String message) implements CappedDeferralRecordRule {
    @Override
    public List<String> check(CappedDeferralRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
