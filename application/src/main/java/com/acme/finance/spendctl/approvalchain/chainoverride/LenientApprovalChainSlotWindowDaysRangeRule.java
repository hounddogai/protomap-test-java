package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;
import java.util.List;

public record LenientApprovalChainSlotWindowDaysRangeRule(int min, int max) implements LenientApprovalChainSlotRule {
    @Override
    public List<String> check(LenientApprovalChainSlot item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
