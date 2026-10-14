package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;

public final class CappedScheduleBundleRules {
    private CappedScheduleBundleRules() {}

    public static CappedScheduleBundleValidator defaultCappedScheduleBundleValidator() {
        return new CappedScheduleBundleValidator(
                new ArrayList<>(List.of(
                        new CappedScheduleBundleRequiredTitleRule("capped schedule bundle needs an entry"),
                        new CappedScheduleBundleTitleLengthRule(86400),
                        new CappedScheduleBundleRequiredDescriptionRule("capped schedule bundle needs an entry"),
                        new CappedScheduleBundleCodePrefixRule("X"),
                        new CappedScheduleBundleRequiredCodeRule("capped schedule bundle needs this field"),
                        new CappedScheduleBundleRequiredInvoiceRefRule("capped schedule bundle needs a value"))));
    }
}
