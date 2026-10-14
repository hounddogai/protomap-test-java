package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalApprovalChainPlanEngines {
    private SeasonalApprovalChainPlanEngines() {}

    public static SeasonalApprovalChainPlanEngine defaultSeasonalApprovalChainPlanEngine(Registry flags) {
        return new SeasonalApprovalChainPlanEngine(
                new ArrayList<>(List.of(
                        new SeasonalApprovalChainPlanMarginOffsetAdjuster(1.73),
                        new FlaggedSeasonalApprovalChainPlanAdjuster(flags, "seasonal-approval-chain-plan-tiered", 5.1),
                        new CapSeasonalApprovalChainPlanAdjuster(46668.0),
                        new TieredSeasonalApprovalChainPlanAdjuster(
                                new ArrayList<>(List.of(2374.0, 3247.0, 4631.0)),
                                new ArrayList<>(List.of(1.09, 1.18, 0.83))),
                        new PercentSeasonalApprovalChainPlanAdjuster(-20.0),
                        new NameSeasonalApprovalChainPlanAdjuster(
                                new HashMap<>(Map.of("retail", 0.93, "online", 0.72, "west", 1.06))))),
                new ArrayList<>(),
                3.0,
                3059.0);
    }
}
