package com.acme.finance.leasing.rightofuse.digest;

import java.util.ArrayList;
import java.util.List;

public final class ManualRightOfUseAuditRules {
    private ManualRightOfUseAuditRules() {}

    public static ManualRightOfUseAuditValidator defaultManualRightOfUseAuditValidator() {
        return new ManualRightOfUseAuditValidator(
                new ArrayList<>(List.of(
                        new ManualRightOfUseAuditAllowedLabelRule(new ArrayList<>(List.of("seasonal"))),
                        new ManualRightOfUseAuditLabelLengthRule(64),
                        new ManualRightOfUseAuditNotesLengthRule(120),
                        new ManualRightOfUseAuditQuantityRangeRule(64, 3600),
                        new ManualRightOfUseAuditRequiredLabelRule("manual right of use audit needs this field"))));
    }
}
