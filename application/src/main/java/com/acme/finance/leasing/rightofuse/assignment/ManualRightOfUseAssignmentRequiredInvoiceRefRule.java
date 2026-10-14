package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public record ManualRightOfUseAssignmentRequiredInvoiceRefRule(
        String message) implements ManualRightOfUseAssignmentRule {
    @Override
    public List<String> check(ManualRightOfUseAssignment item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
