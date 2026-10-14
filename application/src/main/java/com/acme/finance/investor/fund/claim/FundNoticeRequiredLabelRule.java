package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public record FundNoticeRequiredLabelRule(String message) implements FundNoticeRule {
    @Override
    public List<String> check(FundNotice item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
