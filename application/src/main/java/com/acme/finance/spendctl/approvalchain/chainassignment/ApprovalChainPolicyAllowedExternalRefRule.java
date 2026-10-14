package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ApprovalChainPolicyAllowedExternalRefRule(List<String> allowed) implements ApprovalChainPolicyRule {
    @Override
    public List<String> check(ApprovalChainPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is below minimum", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
