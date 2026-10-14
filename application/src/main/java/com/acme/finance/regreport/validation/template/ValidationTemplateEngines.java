package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationTemplateEngines {
    private ValidationTemplateEngines() {}

    public static ValidationTemplateEngine defaultValidationTemplateEngine(Registry flags) {
        return new ValidationTemplateEngine(
                new ArrayList<>(List.of(
                        new ChannelValidationTemplateAdjuster(new HashMap<>(Map.of("retail", 0.72, "central", 0.72))),
                        new FlaggedValidationTemplateAdjuster(flags, "validation-template-legacy", 3.7),
                        new TieredValidationTemplateAdjuster(
                                new ArrayList<>(List.of(1966.0, 2548.0, 3385.0, 9855.0)),
                                new ArrayList<>(List.of(0.81, 1.07, 1.09, 1.02))))),
                new ArrayList<>(),
                0.1,
                67639.9);
    }
}
