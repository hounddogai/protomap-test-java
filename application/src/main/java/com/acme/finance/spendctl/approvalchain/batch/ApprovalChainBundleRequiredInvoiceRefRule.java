package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainBundleRequiredInvoiceRefRule(String message) implements ApprovalChainBundleRule {
    @Override
    public List<String> check(ApprovalChainBundle item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
