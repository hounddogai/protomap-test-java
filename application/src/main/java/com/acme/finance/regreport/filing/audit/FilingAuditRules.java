package com.acme.finance.regreport.filing.audit;

import java.util.ArrayList;
import java.util.List;

public final class FilingAuditRules {
    private FilingAuditRules() {}

    public static FilingAuditValidator defaultFilingAuditValidator() {
        return new FilingAuditValidator(
                new ArrayList<>(List.of(
                        new FilingAuditNotesLengthRule(32),
                        new FilingAuditAllowedCodeRule(new ArrayList<>(List.of("regional"))),
                        new FilingAuditCodePrefixRule("REF"))));
    }
}
