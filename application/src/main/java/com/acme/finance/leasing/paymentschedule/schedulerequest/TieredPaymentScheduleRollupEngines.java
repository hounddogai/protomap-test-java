package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredPaymentScheduleRollupEngines {
    private TieredPaymentScheduleRollupEngines() {}

    public static TieredPaymentScheduleRollupEngine defaultTieredPaymentScheduleRollupEngine() {
        return new TieredPaymentScheduleRollupEngine(
                new ArrayList<>(List.of(
                        new PercentTieredPaymentScheduleRollupAdjuster(-20.0),
                        new TieredTieredPaymentScheduleRollupAdjuster(
                                new ArrayList<>(List.of(781.0, 3569.0, 9413.0)),
                                new ArrayList<>(List.of(1.14, 1.0, 0.99))),
                        new CapTieredPaymentScheduleRollupAdjuster(27490.0),
                        new TitleTieredPaymentScheduleRollupAdjuster(new HashMap<>(Map.of("south", 1.02, "online", 0.8))),
                        new TieredPaymentScheduleRollupApprovalLimitOffsetAdjuster(0.4))),
                new ArrayList<>(),
                2.4,
                96804.0);
    }
}
