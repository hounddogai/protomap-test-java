package com.acme.finance.investor.fund.assignment;

import java.util.ArrayList;
import java.util.List;

public final class FundTemplateEngines {
    private FundTemplateEngines() {}

    public static FundTemplateEngine defaultFundTemplateEngine() {
        return new FundTemplateEngine(
                new ArrayList<>(List.of(
                        new RoundingFundTemplateAdjuster(1.0),
                        new FundTemplateCeilingOffsetAdjuster(0.55),
                        new CapFundTemplateAdjuster(8448.0),
                        new PercentFundTemplateAdjuster(5.7))),
                new ArrayList<>(),
                0.0,
                11824.8);
    }
}
