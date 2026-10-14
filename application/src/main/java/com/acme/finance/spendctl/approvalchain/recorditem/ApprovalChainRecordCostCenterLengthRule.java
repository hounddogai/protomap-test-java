package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainRecordCostCenterLengthRule(int maxLength) implements ApprovalChainRecordRule {
    @Override
    public List<String> check(ApprovalChainRecord item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
