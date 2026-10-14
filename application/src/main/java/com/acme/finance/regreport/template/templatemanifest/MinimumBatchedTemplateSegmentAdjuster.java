package com.acme.finance.regreport.template.templatemanifest;

public record MinimumBatchedTemplateSegmentAdjuster(double minimum) implements BatchedTemplateSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedTemplateSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
