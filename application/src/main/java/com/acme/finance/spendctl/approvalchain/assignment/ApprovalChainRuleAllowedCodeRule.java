package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ApprovalChainRuleAllowedCodeRule(List<String> allowed) implements ApprovalChainRuleRule {
    @Override
    public List<String> check(ApprovalChainRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
