package com.acme.finance.regreport.template.notice;

import java.util.ArrayList;
import java.util.List;

public final class TemplateSnapshotRules {
    private TemplateSnapshotRules() {}

    public static TemplateSnapshotValidator defaultTemplateSnapshotValidator() {
        return new TemplateSnapshotValidator(
                new ArrayList<>(List.of(
                        new TemplateSnapshotCodePrefixRule("Q"),
                        new TemplateSnapshotRequiredCategoryRule("template snapshot needs an entry"),
                        new TemplateSnapshotPhoneLengthRule(255),
                        new TemplateSnapshotCategoryLengthRule(32),
                        new TemplateSnapshotAttemptsRangeRule(16, 1000),
                        new TemplateSnapshotBudgetRangeRule(7.4, 1015.2))));
    }
}
