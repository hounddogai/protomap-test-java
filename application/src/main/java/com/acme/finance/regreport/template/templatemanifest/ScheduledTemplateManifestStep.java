package com.acme.finance.regreport.template.templatemanifest;

/** One step of the scheduled template manifest calculation. */
public interface ScheduledTemplateManifestStep {
    String describe();

    double adjust(ScheduledTemplateManifest item, double value);
}
