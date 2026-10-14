package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PlanVersionAgreementEngines {
    private PlanVersionAgreementEngines() {}

    public static PlanVersionAgreementEngine defaultPlanVersionAgreementEngine(Registry flags) {
        return new PlanVersionAgreementEngine(
                new ArrayList<>(List.of(
                        new FlaggedPlanVersionAgreementAdjuster(flags, "plan-version-agreement-pending", -1.3),
                        new RoundingPlanVersionAgreementAdjuster(1.0),
                        new PlanVersionAgreementDurationMinutesOffsetAdjuster(1.94))),
                new ArrayList<>(),
                1.5,
                50272.3);
    }
}
