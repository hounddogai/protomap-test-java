package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ApprovalChainBudgetAllowedCodeRule(List<String> allowed) implements ApprovalChainBudgetRule {
    @Override
    public List<String> check(ApprovalChainBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
