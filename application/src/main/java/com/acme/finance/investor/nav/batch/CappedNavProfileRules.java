package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public final class CappedNavProfileRules {
    private CappedNavProfileRules() {}

    public static CappedNavProfileValidator defaultCappedNavProfileValidator() {
        return new CappedNavProfileValidator(
                new ArrayList<>(List.of(
                        new CappedNavProfileCodeLengthRule(255),
                        new CappedNavProfileNameLengthRule(32),
                        new CappedNavProfileRequiredChannelRule("capped nav profile needs a value"))));
    }
}
