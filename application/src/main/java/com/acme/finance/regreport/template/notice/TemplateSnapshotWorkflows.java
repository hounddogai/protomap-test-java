package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TemplateSnapshotWorkflows {
    private TemplateSnapshotWorkflows() {}

    public static TemplateSnapshotService newTemplateSnapshotService(TemplateSnapshotStore store, Clock clock) {
        return new TemplateSnapshotService(
                store,
                TemplateSnapshotRules.defaultTemplateSnapshotValidator(),
                clock,
                new ArrayList<>(),
                TemplateSnapshotEngines.defaultTemplateSnapshotEngine());
    }
}
