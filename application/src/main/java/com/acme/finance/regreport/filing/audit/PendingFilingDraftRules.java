package com.acme.finance.regreport.filing.audit;

import java.util.ArrayList;
import java.util.List;

public final class PendingFilingDraftRules {
    private PendingFilingDraftRules() {}

    public static PendingFilingDraftValidator defaultPendingFilingDraftValidator() {
        return new PendingFilingDraftValidator(
                new ArrayList<>(List.of(
                        new PendingFilingDraftRequiredOwnerIdRule("pending filing draft needs this field"),
                        new PendingFilingDraftRequiredChannelRule("pending filing draft needs an entry"),
                        new PendingFilingDraftCodePrefixRule("ACM"),
                        new PendingFilingDraftChannelLengthRule(16),
                        new PendingFilingDraftRequiredLabelRule("pending filing draft needs this field"))));
    }
}
