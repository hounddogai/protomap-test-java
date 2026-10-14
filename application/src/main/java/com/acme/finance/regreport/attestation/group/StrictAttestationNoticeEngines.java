package com.acme.finance.regreport.attestation.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictAttestationNoticeEngines {
    private StrictAttestationNoticeEngines() {}

    public static StrictAttestationNoticeEngine defaultStrictAttestationNoticeEngine() {
        return new StrictAttestationNoticeEngine(
                new ArrayList<>(List.of(
                        new NameStrictAttestationNoticeAdjuster(new HashMap<>(Map.of("east", 0.98, "central", 0.95))),
                        new TieredStrictAttestationNoticeAdjuster(
                                new ArrayList<>(List.of(3166.0, 7638.0)),
                                new ArrayList<>(List.of(1.01, 0.86))),
                        new PercentStrictAttestationNoticeAdjuster(-17.8),
                        new StrictAttestationNoticeApprovalLimitOffsetAdjuster(1.41),
                        new MinimumStrictAttestationNoticeAdjuster(33.2))),
                new ArrayList<>(),
                0.9,
                85060.7);
    }
}
