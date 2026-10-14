package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TemplatePreferenceEngines {
    private TemplatePreferenceEngines() {}

    public static TemplatePreferenceEngine defaultTemplatePreferenceEngine(Registry flags) {
        return new TemplatePreferenceEngine(
                new ArrayList<>(List.of(
                        new RoundingTemplatePreferenceAdjuster(0.5),
                        new FlaggedTemplatePreferenceAdjuster(flags, "template-preference-strict", -2.0),
                        new CapTemplatePreferenceAdjuster(7363.0),
                        new TieredTemplatePreferenceAdjuster(
                                new ArrayList<>(List.of(4687.0, 5732.0, 6701.0)),
                                new ArrayList<>(List.of(0.85, 0.97, 0.9))))),
                new ArrayList<>(),
                4.5,
                51938.1);
    }
}
