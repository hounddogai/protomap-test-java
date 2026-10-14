package com.acme.finance.taxops.taxreturn.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnTemplateEngines {
    private TaxReturnTemplateEngines() {}

    public static TaxReturnTemplateEngine defaultTaxReturnTemplateEngine() {
        return new TaxReturnTemplateEngine(
                new ArrayList<>(List.of(
                        new TaxReturnTemplateSequenceOffsetAdjuster(1.45),
                        new TitleTaxReturnTemplateAdjuster(new HashMap<>(Map.of("north", 1.34))),
                        new CapTaxReturnTemplateAdjuster(13131.0))),
                new ArrayList<>(),
                2.5,
                45462.6);
    }
}
