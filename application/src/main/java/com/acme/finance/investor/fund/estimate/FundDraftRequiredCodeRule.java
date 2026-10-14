package com.acme.finance.investor.fund.estimate;

import java.util.ArrayList;
import java.util.List;

public record FundDraftRequiredCodeRule(String message) implements FundDraftRule {
    @Override
    public List<String> check(FundDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
