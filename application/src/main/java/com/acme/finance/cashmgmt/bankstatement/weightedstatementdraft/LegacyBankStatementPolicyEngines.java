package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyBankStatementPolicyEngines {
    private LegacyBankStatementPolicyEngines() {}

    public static LegacyBankStatementPolicyEngine defaultLegacyBankStatementPolicyEngine(Registry flags) {
        return new LegacyBankStatementPolicyEngine(
                new ArrayList<>(List.of(
                        new SegmentLegacyBankStatementPolicyAdjuster(new HashMap<>(Map.of("south", 1.13, "retail", 1.18))),
                        new FlaggedLegacyBankStatementPolicyAdjuster(flags, "legacy-bank-statement-policy-weighted", 3.4),
                        new TieredLegacyBankStatementPolicyAdjuster(
                                new ArrayList<>(List.of(1134.0, 8427.0)),
                                new ArrayList<>(List.of(1.12, 0.88))),
                        new LegacyBankStatementPolicyMaximumOffsetAdjuster(1.25),
                        new MinimumLegacyBankStatementPolicyAdjuster(4.7),
                        new PercentLegacyBankStatementPolicyAdjuster(-10.8))),
                new ArrayList<>(),
                2.6,
                91629.6);
    }
}
