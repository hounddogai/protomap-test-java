package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateAgreementEngines {
    private TemplateAgreementEngines() {}

    public static TemplateAgreementEngine defaultTemplateAgreementEngine() {
        return new TemplateAgreementEngine(
                new ArrayList<>(List.of(
                        new TemplateAgreementEndsAtOffsetAdjuster(1.85),
                        new TieredTemplateAgreementAdjuster(
                                new ArrayList<>(List.of(4430.0, 5009.0, 9372.0)),
                                new ArrayList<>(List.of(0.96, 0.84, 0.93))),
                        new MinimumTemplateAgreementAdjuster(41.2),
                        new LabelTemplateAgreementAdjuster(new HashMap<>(Map.of("north", 1.08, "west", 0.89, "central", 0.78))))),
                new ArrayList<>(),
                0.6,
                90027.0);
    }
}
