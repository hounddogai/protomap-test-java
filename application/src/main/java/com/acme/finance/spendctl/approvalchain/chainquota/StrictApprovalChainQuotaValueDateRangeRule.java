package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public record StrictApprovalChainQuotaValueDateRangeRule(int min, int max) implements StrictApprovalChainQuotaRule {
    @Override
    public List<String> check(StrictApprovalChainQuota item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
