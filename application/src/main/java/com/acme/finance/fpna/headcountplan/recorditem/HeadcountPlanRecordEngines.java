package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanRecordEngines {
    private HeadcountPlanRecordEngines() {}

    public static HeadcountPlanRecordEngine defaultHeadcountPlanRecordEngine(Registry flags) {
        return new HeadcountPlanRecordEngine(
                new ArrayList<>(List.of(
                        new MinimumHeadcountPlanRecordAdjuster(40.9),
                        new PercentHeadcountPlanRecordAdjuster(-20.2),
                        new FlaggedHeadcountPlanRecordAdjuster(flags, "headcount-plan-record-weighted", -4.0),
                        new RoundingHeadcountPlanRecordAdjuster(5.0),
                        new CapHeadcountPlanRecordAdjuster(27506.0))),
                new ArrayList<>(),
                1.5,
                95870.5);
    }
}
