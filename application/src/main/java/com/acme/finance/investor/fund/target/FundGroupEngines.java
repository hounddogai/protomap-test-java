package com.acme.finance.investor.fund.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FundGroupEngines {
    private FundGroupEngines() {}

    public static FundGroupEngine defaultFundGroupEngine(Registry flags) {
        return new FundGroupEngine(
                new ArrayList<>(List.of(
                        new CapFundGroupAdjuster(3921.0),
                        new PercentFundGroupAdjuster(4.2),
                        new FundGroupLimitOffsetAdjuster(0.06),
                        new FlaggedFundGroupAdjuster(flags, "fund-group-tiered", -9.4),
                        new MinimumFundGroupAdjuster(31.1),
                        new TitleFundGroupAdjuster(new HashMap<>(Map.of("north", 1.07))))),
                new ArrayList<>(),
                2.0,
                91620.1);
    }
}
