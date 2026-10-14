package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundRequestEngines {
    private FundRequestEngines() {}

    public static FundRequestEngine defaultFundRequestEngine(Registry flags) {
        return new FundRequestEngine(
                new ArrayList<>(List.of(
                        new RoundingFundRequestAdjuster(0.05),
                        new MinimumFundRequestAdjuster(28.8),
                        new TitleFundRequestAdjuster(new HashMap<>(Map.of("central", 1.16))),
                        new FlaggedFundRequestAdjuster(flags, "fund-request-primary", -2.7),
                        new PercentFundRequestAdjuster(-2.3),
                        new CapFundRequestAdjuster(46621.0))),
                new ArrayList<>(),
                3.1,
                64925.0);
    }
}
