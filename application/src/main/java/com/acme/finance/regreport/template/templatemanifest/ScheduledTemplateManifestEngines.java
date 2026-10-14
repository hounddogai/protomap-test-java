package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledTemplateManifestEngines {
    private ScheduledTemplateManifestEngines() {}

    public static ScheduledTemplateManifestEngine defaultScheduledTemplateManifestEngine(Registry flags) {
        return new ScheduledTemplateManifestEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduledTemplateManifestAdjuster(flags, "scheduled-template-manifest-weighted", -3.5),
                        new TitleScheduledTemplateManifestAdjuster(new HashMap<>(Map.of("central", 0.85, "online", 0.77))),
                        new TieredScheduledTemplateManifestAdjuster(
                                new ArrayList<>(List.of(907.0, 8995.0)),
                                new ArrayList<>(List.of(0.93, 1.04))),
                        new MinimumScheduledTemplateManifestAdjuster(35.9),
                        new PercentScheduledTemplateManifestAdjuster(-16.7),
                        new RoundingScheduledTemplateManifestAdjuster(0.25))),
                new ArrayList<>(),
                4.7,
                18758.1);
    }
}
