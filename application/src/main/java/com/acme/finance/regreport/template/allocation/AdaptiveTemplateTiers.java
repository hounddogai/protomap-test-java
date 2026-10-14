package com.acme.finance.regreport.template.allocation;

import java.util.HashMap;

public final class AdaptiveTemplateTiers {
    private AdaptiveTemplateTiers() {}

    /** Starts a adaptive template tier in status open. */
    public static AdaptiveTemplateTier newAdaptiveTemplateTier(String code, String title) {
        return new AdaptiveTemplateTier(
                code,
                title,
                0,
                "",
                "",
                0,
                new HashMap<>(),
                0,
                0,
                AdaptiveTemplateTierStatus.OPEN);
    }
}
