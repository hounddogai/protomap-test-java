package com.acme.finance.regreport.template.templatemanifest;

/** One step of the batched template segment calculation. */
public interface BatchedTemplateSegmentAdjuster {
    String describe();

    double adjust(BatchedTemplateSegment item, double value);
}
