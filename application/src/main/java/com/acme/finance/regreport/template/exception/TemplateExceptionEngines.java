package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TemplateExceptionEngines {
    private TemplateExceptionEngines() {}

    public static TemplateExceptionEngine defaultTemplateExceptionEngine(Registry flags) {
        return new TemplateExceptionEngine(
                new ArrayList<>(List.of(
                        new CapTemplateExceptionAdjuster(7750.0),
                        new TieredTemplateExceptionAdjuster(
                                new ArrayList<>(List.of(2017.0, 8258.0, 8697.0)),
                                new ArrayList<>(List.of(0.95, 1.02, 0.92))),
                        new FlaggedTemplateExceptionAdjuster(flags, "template-exception-strict", -3.0))),
                new ArrayList<>(),
                0.9,
                81488.6);
    }
}
