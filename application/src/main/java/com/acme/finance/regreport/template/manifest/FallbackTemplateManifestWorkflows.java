package com.acme.finance.regreport.template.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackTemplateManifestWorkflows {
    private FallbackTemplateManifestWorkflows() {}

    public static FallbackTemplateManifestCoordinator newFallbackTemplateManifestCoordinator(FallbackTemplateManifestStore store, Clock clock, Registry flags) {
        return new FallbackTemplateManifestCoordinator(
                store,
                FallbackTemplateManifestRules.defaultFallbackTemplateManifestValidator(),
                clock,
                new ArrayList<>(),
                FallbackTemplateManifestEngines.defaultFallbackTemplateManifestEngine(flags));
    }
}
