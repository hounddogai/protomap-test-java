package com.acme.finance.regreport.template.notice;

/** One step of the template snapshot calculation. */
public interface TemplateSnapshotModifier {
    String describe();

    double adjust(TemplateSnapshot item, double value);
}
