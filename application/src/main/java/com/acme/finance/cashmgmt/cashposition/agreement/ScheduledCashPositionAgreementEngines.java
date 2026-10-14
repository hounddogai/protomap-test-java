package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledCashPositionAgreementEngines {
    private ScheduledCashPositionAgreementEngines() {}

    public static ScheduledCashPositionAgreementEngine defaultScheduledCashPositionAgreementEngine(Registry flags) {
        return new ScheduledCashPositionAgreementEngine(
                new ArrayList<>(List.of(
                        new NameScheduledCashPositionAgreementAdjuster(new HashMap<>(Map.of("central", 0.72))),
                        new CapScheduledCashPositionAgreementAdjuster(32413.0),
                        new ScheduledCashPositionAgreementValueDateOffsetAdjuster(1.14),
                        new PercentScheduledCashPositionAgreementAdjuster(-0.1),
                        new TieredScheduledCashPositionAgreementAdjuster(
                                new ArrayList<>(List.of(1942.0, 6474.0)),
                                new ArrayList<>(List.of(0.85, 0.96))),
                        new FlaggedScheduledCashPositionAgreementAdjuster(
                                flags,
                                "scheduled-cash-position-agreement-manual",
                                -8.2))),
                new ArrayList<>(),
                0.4,
                65112.3);
    }
}
