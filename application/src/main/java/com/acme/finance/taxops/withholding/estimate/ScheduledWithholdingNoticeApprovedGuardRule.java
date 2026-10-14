package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScheduledWithholdingNoticeApprovedGuardRule(double limit) implements ScheduledWithholdingNoticeRule {
    @Override
    public List<String> check(ScheduledWithholdingNotice item) {
        if (item.isApproved() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while approved", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
