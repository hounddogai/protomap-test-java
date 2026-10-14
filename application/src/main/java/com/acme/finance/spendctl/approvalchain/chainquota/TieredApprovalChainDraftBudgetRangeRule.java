package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public record TieredApprovalChainDraftBudgetRangeRule(double min, double max) implements TieredApprovalChainDraftRule {
    @Override
    public List<String> check(TieredApprovalChainDraft item) {
        double value = item.getBudget();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("budget %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("budget %s is above %s", value, max));
        }
        return problems;
    }
}
