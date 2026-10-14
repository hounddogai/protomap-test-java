package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;

public final class FundAgreementEngines {
    private FundAgreementEngines() {}

    public static FundAgreementEngine defaultFundAgreementEngine() {
        return new FundAgreementEngine(
                new ArrayList<>(List.of(
                        new MinimumFundAgreementAdjuster(30.4),
                        new TieredFundAgreementAdjuster(
                                new ArrayList<>(List.of(1032.0, 5902.0, 7023.0, 8431.0)),
                                new ArrayList<>(List.of(1.11, 0.88, 0.87, 1.06))),
                        new CapFundAgreementAdjuster(22161.0),
                        new RoundingFundAgreementAdjuster(5.0))),
                new ArrayList<>(),
                0.4,
                15985.6);
    }
}
