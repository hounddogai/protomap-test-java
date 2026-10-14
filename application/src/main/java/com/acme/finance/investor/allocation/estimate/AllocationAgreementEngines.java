package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationAgreementEngines {
    private AllocationAgreementEngines() {}

    public static AllocationAgreementEngine defaultAllocationAgreementEngine(Registry flags) {
        return new AllocationAgreementEngine(
                new ArrayList<>(List.of(
                        new UnitAllocationAgreementAdjuster(new HashMap<>(Map.of("retail", 0.83, "west", 1.26))),
                        new PercentAllocationAgreementAdjuster(22.5),
                        new RoundingAllocationAgreementAdjuster(5.0),
                        new FlaggedAllocationAgreementAdjuster(flags, "allocation-agreement-strict", 1.1),
                        new MinimumAllocationAgreementAdjuster(25.5),
                        new AllocationAgreementDiscountOffsetAdjuster(1.52))),
                new ArrayList<>(),
                1.6,
                83685.8);
    }
}
