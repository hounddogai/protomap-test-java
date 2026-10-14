package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;

public record StrictAllocationNoticeFiscalPeriodLengthRule(int maxLength) implements StrictAllocationNoticeRule {
    @Override
    public List<String> check(StrictAllocationNotice item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
