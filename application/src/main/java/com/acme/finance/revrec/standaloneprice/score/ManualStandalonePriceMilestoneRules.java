package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;

public final class ManualStandalonePriceMilestoneRules {
    private ManualStandalonePriceMilestoneRules() {}

    public static ManualStandalonePriceMilestoneValidator defaultManualStandalonePriceMilestoneValidator() {
        return new ManualStandalonePriceMilestoneValidator(
                new ArrayList<>(List.of(
                        new ManualStandalonePriceMilestoneBookingDateRangeRule(80, 3600),
                        new ManualStandalonePriceMilestoneAllowedTitleRule(new ArrayList<>(List.of("global", "primary"))),
                        new ManualStandalonePriceMilestoneGraceDaysRangeRule(1000, 86400))));
    }
}
