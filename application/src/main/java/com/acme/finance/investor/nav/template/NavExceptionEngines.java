package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class NavExceptionEngines {
    private NavExceptionEngines() {}

    public static NavExceptionEngine defaultNavExceptionEngine(Registry flags) {
        return new NavExceptionEngine(
                new ArrayList<>(List.of(
                        new CapNavExceptionAdjuster(5146.0),
                        new MinimumNavExceptionAdjuster(45.5),
                        new FlaggedNavExceptionAdjuster(flags, "nav-exception-pending", -1.7))),
                new ArrayList<>(),
                0.1,
                79041.1);
    }
}
