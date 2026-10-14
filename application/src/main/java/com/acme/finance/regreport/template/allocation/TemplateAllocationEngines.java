package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateAllocationEngines {
    private TemplateAllocationEngines() {}

    public static TemplateAllocationEngine defaultTemplateAllocationEngine(Registry flags) {
        return new TemplateAllocationEngine(
                new ArrayList<>(List.of(
                        new TitleTemplateAllocationAdjuster(new HashMap<>(Map.of("north", 0.78, "online", 1.14, "south", 1.19))),
                        new FlaggedTemplateAllocationAdjuster(flags, "template-allocation-fallback", 4.8),
                        new RoundingTemplateAllocationAdjuster(0.5))),
                new ArrayList<>(),
                2.6,
                78326.8);
    }
}
