package com.acme.finance.regreport.template.templatemanifest;

public record CapBatchedTemplateSegmentAdjuster(double cap) implements BatchedTemplateSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedTemplateSegment item, double value) {
        return Math.min(value, cap);
    }
}
