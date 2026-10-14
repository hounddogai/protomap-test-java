package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanAgreementEngines {
    private HeadcountPlanAgreementEngines() {}

    public static HeadcountPlanAgreementEngine defaultHeadcountPlanAgreementEngine(Registry flags) {
        return new HeadcountPlanAgreementEngine(
                new ArrayList<>(List.of(
                        new FlaggedHeadcountPlanAgreementAdjuster(flags, "headcount-plan-agreement-primary", 9.2),
                        new PercentHeadcountPlanAgreementAdjuster(-22.3),
                        new RoundingHeadcountPlanAgreementAdjuster(0.5),
                        new MinimumHeadcountPlanAgreementAdjuster(40.4),
                        new HeadcountPlanAgreementWeightOffsetAdjuster(1.5))),
                new ArrayList<>(),
                2.0,
                81786.4);
    }
}
