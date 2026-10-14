package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateDigestEngines {
    private TemplateDigestEngines() {}

    public static TemplateDigestEngine defaultTemplateDigestEngine(Registry flags) {
        return new TemplateDigestEngine(
                new ArrayList<>(List.of(
                        new PercentTemplateDigestAdjuster(-15.6),
                        new NameTemplateDigestAdjuster(new HashMap<>(Map.of("south", 1.34))),
                        new CapTemplateDigestAdjuster(44371.0),
                        new FlaggedTemplateDigestAdjuster(flags, "template-digest-adaptive", -6.8))),
                new ArrayList<>(),
                0.2,
                80158.3);
    }
}
