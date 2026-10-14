package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public final class RegionalAllocationItemEngines {
    private RegionalAllocationItemEngines() {}

    public static RegionalAllocationItemEngine defaultRegionalAllocationItemEngine() {
        return new RegionalAllocationItemEngine(
                new ArrayList<>(List.of(
                        new CapRegionalAllocationItemAdjuster(35379.0),
                        new TieredRegionalAllocationItemAdjuster(
                                new ArrayList<>(List.of(261.0, 3387.0, 4308.0, 9574.0)),
                                new ArrayList<>(List.of(1.16, 0.84, 0.9, 1.12))),
                        new RoundingRegionalAllocationItemAdjuster(5.0),
                        new PercentRegionalAllocationItemAdjuster(19.0),
                        new RegionalAllocationItemMaximumOffsetAdjuster(0.71))),
                new ArrayList<>(),
                0.7,
                24781.0);
    }
}
