package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCollateralNoticeCodeLengthRule(int maxLength) implements ScheduledCollateralNoticeRule {
    @Override
    public List<String> check(ScheduledCollateralNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
