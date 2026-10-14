package com.acme.finance.taxops.taxreturn.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnTemplateWorkflows {
    private TaxReturnTemplateWorkflows() {}

    public static TaxReturnTemplateDesk newTaxReturnTemplateDesk(TaxReturnTemplateStore store, Clock clock) {
        return new TaxReturnTemplateDesk(
                store,
                TaxReturnTemplateRules.defaultTaxReturnTemplateValidator(),
                clock,
                new ArrayList<>(),
                TaxReturnTemplateEngines.defaultTaxReturnTemplateEngine());
    }
}
