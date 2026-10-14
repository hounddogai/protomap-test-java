package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;

public final class FilingDraftRules {
    private FilingDraftRules() {}

    public static FilingDraftValidator defaultFilingDraftValidator() {
        return new FilingDraftValidator(
                new ArrayList<>(List.of(
                        new FilingDraftApprovalLimitRangeRule(8.2, 3058.2),
                        new FilingDraftRequiredTitleRule("filing draft needs a value"),
                        new FilingDraftRequiredChannelRule("filing draft needs this field"))));
    }
}
