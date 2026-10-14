package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;
import java.util.List;

public record WithholdingNoticeRequiredSummaryRule(String message) implements WithholdingNoticeRule {
    @Override
    public List<String> check(WithholdingNotice item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
