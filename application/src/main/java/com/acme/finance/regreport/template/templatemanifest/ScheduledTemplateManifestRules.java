package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledTemplateManifestRules {
    private ScheduledTemplateManifestRules() {}

    public static ScheduledTemplateManifestValidator defaultScheduledTemplateManifestValidator() {
        return new ScheduledTemplateManifestValidator(
                new ArrayList<>(List.of(
                        new ScheduledTemplateManifestRequiredExternalRefRule("scheduled template manifest needs a value"),
                        new ScheduledTemplateManifestOwnerIdLengthRule(64),
                        new ScheduledTemplateManifestExternalRefLengthRule(16),
                        new ScheduledTemplateManifestCodeLengthRule(1000))));
    }
}
