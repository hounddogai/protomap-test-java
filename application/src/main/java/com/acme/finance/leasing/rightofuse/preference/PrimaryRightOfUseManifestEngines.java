package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryRightOfUseManifestEngines {
    private PrimaryRightOfUseManifestEngines() {}

    public static PrimaryRightOfUseManifestEngine defaultPrimaryRightOfUseManifestEngine(Registry flags) {
        return new PrimaryRightOfUseManifestEngine(
                new ArrayList<>(List.of(
                        new FlaggedPrimaryRightOfUseManifestAdjuster(flags, "primary-right-of-use-manifest-scheduled", -2.6),
                        new CapPrimaryRightOfUseManifestAdjuster(13127.0),
                        new TieredPrimaryRightOfUseManifestAdjuster(
                                new ArrayList<>(List.of(2531.0, 9296.0)),
                                new ArrayList<>(List.of(1.14, 1.1))))),
                new ArrayList<>(),
                1.9,
                4334.7);
    }
}
