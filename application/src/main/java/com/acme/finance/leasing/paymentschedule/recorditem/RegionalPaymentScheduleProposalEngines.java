package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalPaymentScheduleProposalEngines {
    private RegionalPaymentScheduleProposalEngines() {}

    public static RegionalPaymentScheduleProposalEngine defaultRegionalPaymentScheduleProposalEngine() {
        return new RegionalPaymentScheduleProposalEngine(
                new ArrayList<>(List.of(
                        new CapRegionalPaymentScheduleProposalAdjuster(3827.0),
                        new RegionalPaymentScheduleProposalMarginOffsetAdjuster(0.92),
                        new RoundingRegionalPaymentScheduleProposalAdjuster(0.5),
                        new CountryRegionalPaymentScheduleProposalAdjuster(new HashMap<>(Map.of("west", 0.81))),
                        new PercentRegionalPaymentScheduleProposalAdjuster(4.1))),
                new ArrayList<>(),
                4.6,
                30399.1);
    }
}
