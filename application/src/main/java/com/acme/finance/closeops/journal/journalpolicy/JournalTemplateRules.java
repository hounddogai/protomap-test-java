package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.List;

public final class JournalTemplateRules {
    private JournalTemplateRules() {}

    public static JournalTemplateValidator defaultJournalTemplateValidator() {
        return new JournalTemplateValidator(
                new ArrayList<>(List.of(
                        new JournalTemplateApprovalLimitRangeRule(8.0, 3406.8),
                        new JournalTemplateNameLengthRule(64),
                        new JournalTemplateCodeLengthRule(3600),
                        new JournalTemplateFxRateRangeRule(0.4, 4198.5))));
    }
}
