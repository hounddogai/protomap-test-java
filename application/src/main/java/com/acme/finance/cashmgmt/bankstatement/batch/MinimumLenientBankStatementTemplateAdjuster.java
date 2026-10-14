package com.acme.finance.cashmgmt.bankstatement.batch;

public record MinimumLenientBankStatementTemplateAdjuster(
        double minimum) implements LenientBankStatementTemplateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientBankStatementTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
