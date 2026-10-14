package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedApprovalChainAssignmentAllowedChannelRule(
        List<String> allowed) implements BatchedApprovalChainAssignmentRule {
    @Override
    public List<String> check(BatchedApprovalChainAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is inconsistent", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
