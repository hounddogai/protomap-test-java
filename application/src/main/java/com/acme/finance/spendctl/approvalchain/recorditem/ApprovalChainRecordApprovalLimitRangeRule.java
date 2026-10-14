package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainRecordApprovalLimitRangeRule(double min, double max) implements ApprovalChainRecordRule {
    @Override
    public List<String> check(ApprovalChainRecord item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
