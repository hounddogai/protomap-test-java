package com.acme.finance.cashmgmt.bankstatement.batch;

public record PercentLenientBankStatementTemplateAdjuster(
        double percent) implements LenientBankStatementTemplateFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientBankStatementTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
