package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualApprovalChainClaimAllowedDescriptionRule(
        List<String> allowed) implements ManualApprovalChainClaimRule {
    @Override
    public List<String> check(ManualApprovalChainClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is blocked", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
