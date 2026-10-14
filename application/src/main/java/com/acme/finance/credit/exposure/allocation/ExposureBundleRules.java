package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ExposureBundleRules {
    private ExposureBundleRules() {}

    public static ExposureBundleValidator defaultExposureBundleValidator() {
        return new ExposureBundleValidator(
                new ArrayList<>(List.of(
                        new ExposureBundleCodeLengthRule(255),
                        new ExposureBundleRequiredCodeRule("exposure bundle needs a value"),
                        new ExposureBundleRequiredCountryRule("exposure bundle needs an entry"))));
    }
}
