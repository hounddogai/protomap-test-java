package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedAttestationNoticeEngines {
    private CappedAttestationNoticeEngines() {}

    public static CappedAttestationNoticeEngine defaultCappedAttestationNoticeEngine() {
        return new CappedAttestationNoticeEngine(
                new ArrayList<>(List.of(
                        new MinimumCappedAttestationNoticeAdjuster(29.2),
                        new PercentCappedAttestationNoticeAdjuster(-9.2),
                        new UnitCappedAttestationNoticeAdjuster(new HashMap<>(Map.of("online", 1.08, "retail", 0.71))),
                        new CapCappedAttestationNoticeAdjuster(3357.0))),
                new ArrayList<>(),
                4.2,
                39932.6);
    }
}
