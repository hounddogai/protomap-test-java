package com.acme.finance.regreport.template.rule;

public final class WeightedTemplateBaselines {
    private WeightedTemplateBaselines() {}

    /** Starts a weighted template baseline in status planned. */
    public static WeightedTemplateBaseline newWeightedTemplateBaseline(String code, String label) {
        return new WeightedTemplateBaseline(code, label, "", 0, "", 0, 0.0, "", WeightedTemplateBaselineStatus.PLANNED);
    }
}
