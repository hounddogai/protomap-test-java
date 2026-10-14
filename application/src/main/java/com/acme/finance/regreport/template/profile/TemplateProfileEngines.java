package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateProfileEngines {
    private TemplateProfileEngines() {}

    public static TemplateProfileEngine defaultTemplateProfileEngine() {
        return new TemplateProfileEngine(
                new ArrayList<>(List.of(
                        new PercentTemplateProfileAdjuster(-20.6),
                        new TemplateProfileAmountOffsetAdjuster(0.27),
                        new TieredTemplateProfileAdjuster(
                                new ArrayList<>(List.of(4812.0, 4836.0)),
                                new ArrayList<>(List.of(1.15, 0.84))),
                        new TitleTemplateProfileAdjuster(new HashMap<>(Map.of("north", 0.76, "south", 1.26))))),
                new ArrayList<>(),
                2.0,
                86491.6);
    }
}
