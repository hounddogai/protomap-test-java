package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateRequestEngines {
    private TemplateRequestEngines() {}

    public static TemplateRequestEngine defaultTemplateRequestEngine(Registry flags) {
        return new TemplateRequestEngine(
                new ArrayList<>(List.of(
                        new CapTemplateRequestAdjuster(4729.0),
                        new NameTemplateRequestAdjuster(new HashMap<>(Map.of("north", 1.05))),
                        new RoundingTemplateRequestAdjuster(5.0),
                        new TieredTemplateRequestAdjuster(
                                new ArrayList<>(List.of(3398.0, 6517.0)),
                                new ArrayList<>(List.of(0.89, 1.05))),
                        new PercentTemplateRequestAdjuster(-14.1),
                        new FlaggedTemplateRequestAdjuster(flags, "template-request-manual", 3.6))),
                new ArrayList<>(),
                0.7,
                29242.3);
    }
}
