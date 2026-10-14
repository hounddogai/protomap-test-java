package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ApprovalChainCycleAllowedLabelRule(List<String> allowed) implements ApprovalChainCycleRule {
    @Override
    public List<String> check(ApprovalChainCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is expired", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
