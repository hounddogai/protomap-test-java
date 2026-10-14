package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ApprovalChainVarianceAllowedNameRule(List<String> allowed) implements ApprovalChainVarianceRule {
    @Override
    public List<String> check(ApprovalChainVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is missing", item.getName())));
        }
        return new ArrayList<>();
    }
}
