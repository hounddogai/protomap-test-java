package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalAttestationNoticeEngines {
    private RegionalAttestationNoticeEngines() {}

    public static RegionalAttestationNoticeEngine defaultRegionalAttestationNoticeEngine(Registry flags) {
        return new RegionalAttestationNoticeEngine(
                new ArrayList<>(List.of(
                        new TitleRegionalAttestationNoticeAdjuster(
                                new HashMap<>(Map.of("central", 1.31, "south", 1.21, "north", 1.38))),
                        new FlaggedRegionalAttestationNoticeAdjuster(flags, "regional-attestation-notice-default", -5.3),
                        new CapRegionalAttestationNoticeAdjuster(34527.0),
                        new TieredRegionalAttestationNoticeAdjuster(
                                new ArrayList<>(List.of(1523.0, 9564.0)),
                                new ArrayList<>(List.of(1.18, 0.86))),
                        new RegionalAttestationNoticeStartsAtOffsetAdjuster(0.71),
                        new PercentRegionalAttestationNoticeAdjuster(-14.3))),
                new ArrayList<>(),
                3.2,
                19310.2);
    }
}
