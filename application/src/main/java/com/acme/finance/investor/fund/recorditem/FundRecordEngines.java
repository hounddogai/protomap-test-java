package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FundRecordEngines {
    private FundRecordEngines() {}

    public static FundRecordEngine defaultFundRecordEngine(Registry flags) {
        return new FundRecordEngine(
                new ArrayList<>(List.of(
                        new PercentFundRecordAdjuster(-19.7),
                        new FlaggedFundRecordAdjuster(flags, "fund-record-manual", -2.8),
                        new CapFundRecordAdjuster(28276.0),
                        new RoundingFundRecordAdjuster(0.1),
                        new MinimumFundRecordAdjuster(37.0),
                        new TieredFundRecordAdjuster(
                                new ArrayList<>(List.of(2617.0, 5721.0)),
                                new ArrayList<>(List.of(0.97, 1.01))))),
                new ArrayList<>(),
                2.9,
                1420.8);
    }
}
