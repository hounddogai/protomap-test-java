package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RightOfUseManifestWorkflows {
    private RightOfUseManifestWorkflows() {}

    public static RightOfUseManifestManager newRightOfUseManifestManager(RightOfUseManifestStore store, Clock clock, Registry flags) {
        return new RightOfUseManifestManager(
                store,
                RightOfUseManifestRules.defaultRightOfUseManifestValidator(),
                clock,
                new ArrayList<>(),
                RightOfUseManifestEngines.defaultRightOfUseManifestEngine(flags));
    }
}
