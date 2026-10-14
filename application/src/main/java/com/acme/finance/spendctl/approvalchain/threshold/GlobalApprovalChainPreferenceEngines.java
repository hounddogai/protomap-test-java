package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalApprovalChainPreferenceEngines {
    private GlobalApprovalChainPreferenceEngines() {}

    public static GlobalApprovalChainPreferenceEngine defaultGlobalApprovalChainPreferenceEngine() {
        return new GlobalApprovalChainPreferenceEngine(
                new ArrayList<>(List.of(
                        new CountryGlobalApprovalChainPreferenceAdjuster(new HashMap<>(Map.of("west", 1.18, "online", 1.3))),
                        new TieredGlobalApprovalChainPreferenceAdjuster(
                                new ArrayList<>(List.of(4107.0, 5271.0, 6001.0, 9273.0)),
                                new ArrayList<>(List.of(1.18, 1.07, 1.2, 1.13))),
                        new MinimumGlobalApprovalChainPreferenceAdjuster(30.9))),
                new ArrayList<>(),
                2.5,
                31699.8);
    }
}
