package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ApprovalChainTierAllowedInvoiceRefRule(List<String> allowed) implements ApprovalChainTierRule {
    @Override
    public List<String> check(ApprovalChainTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is inconsistent", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
