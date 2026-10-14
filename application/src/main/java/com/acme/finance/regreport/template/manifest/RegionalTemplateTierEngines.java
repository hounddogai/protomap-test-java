package com.acme.finance.regreport.template.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalTemplateTierEngines {
    private RegionalTemplateTierEngines() {}

    public static RegionalTemplateTierEngine defaultRegionalTemplateTierEngine() {
        return new RegionalTemplateTierEngine(
                new ArrayList<>(List.of(
                        new MinimumRegionalTemplateTierAdjuster(15.6),
                        new NameRegionalTemplateTierAdjuster(new HashMap<>(Map.of("east", 1.36, "west", 1.3, "retail", 0.86))),
                        new RegionalTemplateTierApprovalLimitOffsetAdjuster(0.16))),
                new ArrayList<>(),
                2.8,
                30302.5);
    }
}
