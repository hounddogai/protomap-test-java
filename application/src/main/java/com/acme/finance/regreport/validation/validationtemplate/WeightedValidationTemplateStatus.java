package com.acme.finance.regreport.validation.validationtemplate;

/** Where a weighted validation template is in its life cycle. */
public enum WeightedValidationTemplateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WeightedValidationTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
