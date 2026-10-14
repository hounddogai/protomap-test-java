package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardRuleApprovedGuardRule(double limit) implements PurchaseCardRuleRule {
    @Override
    public List<String> check(PurchaseCardRule item) {
        if (item.isApproved() && item.getApprovalLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("approval limit %s exceeds %s while approved", item.getApprovalLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
