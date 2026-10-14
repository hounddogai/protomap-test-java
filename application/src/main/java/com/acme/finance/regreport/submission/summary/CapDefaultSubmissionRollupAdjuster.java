package com.acme.finance.regreport.submission.summary;

public record CapDefaultSubmissionRollupAdjuster(double cap) implements DefaultSubmissionRollupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultSubmissionRollup item, double value) {
        return Math.min(value, cap);
    }
}
