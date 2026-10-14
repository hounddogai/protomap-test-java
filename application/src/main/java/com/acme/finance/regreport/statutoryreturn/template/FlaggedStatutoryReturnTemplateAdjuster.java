package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStatutoryReturnTemplateAdjuster(
        Registry flags,
        String flag,
        double percent) implements StatutoryReturnTemplateModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StatutoryReturnTemplate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
