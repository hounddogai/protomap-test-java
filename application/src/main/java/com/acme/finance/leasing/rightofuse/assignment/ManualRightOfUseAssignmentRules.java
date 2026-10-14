package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public final class ManualRightOfUseAssignmentRules {
    private ManualRightOfUseAssignmentRules() {}

    public static ManualRightOfUseAssignmentValidator defaultManualRightOfUseAssignmentValidator() {
        return new ManualRightOfUseAssignmentValidator(
                new ArrayList<>(List.of(
                        new ManualRightOfUseAssignmentBookingDateRangeRule(120, 86400),
                        new ManualRightOfUseAssignmentPriorityRangeRule(16, 120),
                        new ManualRightOfUseAssignmentBatchSizeRangeRule(16, 86400),
                        new ManualRightOfUseAssignmentTitleLengthRule(32),
                        new ManualRightOfUseAssignmentRequiredInvoiceRefRule("manual right of use assignment needs an entry"))));
    }
}
