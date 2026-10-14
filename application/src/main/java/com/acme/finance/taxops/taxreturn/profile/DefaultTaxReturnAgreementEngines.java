package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultTaxReturnAgreementEngines {
    private DefaultTaxReturnAgreementEngines() {}

    public static DefaultTaxReturnAgreementEngine defaultDefaultTaxReturnAgreementEngine(Registry flags) {
        return new DefaultTaxReturnAgreementEngine(
                new ArrayList<>(List.of(
                        new TieredDefaultTaxReturnAgreementAdjuster(
                                new ArrayList<>(List.of(1158.0, 6583.0)),
                                new ArrayList<>(List.of(1.17, 0.97))),
                        new CapDefaultTaxReturnAgreementAdjuster(2503.0),
                        new MinimumDefaultTaxReturnAgreementAdjuster(32.3),
                        new PercentDefaultTaxReturnAgreementAdjuster(-8.5),
                        new FlaggedDefaultTaxReturnAgreementAdjuster(flags, "default-tax-return-agreement-manual", 0.4))),
                new ArrayList<>(),
                4.2,
                8009.5);
    }
}
