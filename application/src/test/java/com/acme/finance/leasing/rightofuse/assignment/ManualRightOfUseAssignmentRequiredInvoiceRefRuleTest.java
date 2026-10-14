package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRightOfUseAssignmentRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        ManualRightOfUseAssignmentRequiredInvoiceRefRule rule = new ManualRightOfUseAssignmentRequiredInvoiceRefRule("manual right of use assignment needs an entry");
        ManualRightOfUseAssignment item = ManualRightOfUseAssignments.newManualRightOfUseAssignment("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
