package com.acme.finance.closeops.consolidation.request;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationExceptionRules {
    private ConsolidationExceptionRules() {}

    public static ConsolidationExceptionValidator defaultConsolidationExceptionValidator() {
        return new ConsolidationExceptionValidator(
                new ArrayList<>(List.of(
                        new ConsolidationExceptionLabelLengthRule(86400),
                        new ConsolidationExceptionRequiredInvoiceRefRule("consolidation exception needs an entry"),
                        new ConsolidationExceptionAllowedContactEmailRule(new ArrayList<>(List.of("rolling", "global"))),
                        new ConsolidationExceptionCodeLengthRule(64))));
    }
}
