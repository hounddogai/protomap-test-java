package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientStatutoryReturnAgreementEngines {
    private LenientStatutoryReturnAgreementEngines() {}

    public static LenientStatutoryReturnAgreementEngine defaultLenientStatutoryReturnAgreementEngine(Registry flags) {
        return new LenientStatutoryReturnAgreementEngine(
                new ArrayList<>(List.of(
                        new TieredLenientStatutoryReturnAgreementAdjuster(
                                new ArrayList<>(List.of(2024.0, 5415.0, 6344.0)),
                                new ArrayList<>(List.of(1.09, 1.12, 1.1))),
                        new FlaggedLenientStatutoryReturnAgreementAdjuster(
                                flags,
                                "lenient-statutory-return-agreement-legacy",
                                -0.5),
                        new CapLenientStatutoryReturnAgreementAdjuster(13939.0))),
                new ArrayList<>(),
                0.6,
                65554.4);
    }
}
