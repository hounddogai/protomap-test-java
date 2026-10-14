package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalBankStatementQuotaEngines {
    private RegionalBankStatementQuotaEngines() {}

    public static RegionalBankStatementQuotaEngine defaultRegionalBankStatementQuotaEngine() {
        return new RegionalBankStatementQuotaEngine(
                new ArrayList<>(List.of(
                        new RegionalBankStatementQuotaCapacityOffsetAdjuster(1.42),
                        new RoundingRegionalBankStatementQuotaAdjuster(0.25),
                        new CapRegionalBankStatementQuotaAdjuster(1389.0),
                        new ChannelRegionalBankStatementQuotaAdjuster(new HashMap<>(Map.of("south", 0.71))))),
                new ArrayList<>(),
                4.5,
                61162.5);
    }
}
