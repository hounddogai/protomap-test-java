package com.acme.finance.investor.nav.navdigest;

import java.util.ArrayList;
import java.util.List;

public final class StrictNavDigestRules {
    private StrictNavDigestRules() {}

    public static StrictNavDigestValidator defaultStrictNavDigestValidator() {
        return new StrictNavDigestValidator(
                new ArrayList<>(List.of(
                        new StrictNavDigestContactEmailLengthRule(64),
                        new StrictNavDigestRequiredCodeRule("strict nav digest needs this field"),
                        new StrictNavDigestLabelLengthRule(16))));
    }
}
