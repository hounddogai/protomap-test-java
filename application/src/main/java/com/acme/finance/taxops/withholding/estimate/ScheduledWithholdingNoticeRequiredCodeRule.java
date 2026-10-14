package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScheduledWithholdingNoticeRequiredCodeRule(String message) implements ScheduledWithholdingNoticeRule {
    @Override
    public List<String> check(ScheduledWithholdingNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
