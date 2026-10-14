package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalApprovalChainAdjustmentAllowedCodeRule(
        List<String> allowed) implements GlobalApprovalChainAdjustmentRule {
    @Override
    public List<String> check(GlobalApprovalChainAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is above maximum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
