package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.List;

public final class DefaultTemplateAdjustmentEngines {
    private DefaultTemplateAdjustmentEngines() {}

    public static DefaultTemplateAdjustmentEngine defaultDefaultTemplateAdjustmentEngine() {
        return new DefaultTemplateAdjustmentEngine(
                new ArrayList<>(List.of(
                        new CapDefaultTemplateAdjustmentAdjuster(13887.0),
                        new TieredDefaultTemplateAdjustmentAdjuster(
                                new ArrayList<>(List.of(900.0, 1050.0, 1068.0, 7357.0)),
                                new ArrayList<>(List.of(1.13, 1.09, 1.06, 0.8))),
                        new PercentDefaultTemplateAdjustmentAdjuster(0.0))),
                new ArrayList<>(),
                4.8,
                20174.6);
    }
}
