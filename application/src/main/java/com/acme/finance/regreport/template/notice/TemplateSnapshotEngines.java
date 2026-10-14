package com.acme.finance.regreport.template.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateSnapshotEngines {
    private TemplateSnapshotEngines() {}

    public static TemplateSnapshotEngine defaultTemplateSnapshotEngine() {
        return new TemplateSnapshotEngine(
                new ArrayList<>(List.of(
                        new RoundingTemplateSnapshotAdjuster(5.0),
                        new PercentTemplateSnapshotAdjuster(12.4),
                        new CapTemplateSnapshotAdjuster(5600.0),
                        new TieredTemplateSnapshotAdjuster(
                                new ArrayList<>(List.of(2207.0, 4021.0)),
                                new ArrayList<>(List.of(0.98, 0.82))),
                        new CategoryTemplateSnapshotAdjuster(new HashMap<>(Map.of("online", 1.03))))),
                new ArrayList<>(),
                1.7,
                26203.6);
    }
}
