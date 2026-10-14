package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;

public final class DefaultFundMappings {
    private DefaultFundMappings() {}

    /** Starts a default fund mapping in status created. */
    public static DefaultFundMapping newDefaultFundMapping(String code, String name) {
        return new DefaultFundMapping(
                code,
                name,
                0.0,
                false,
                0,
                0,
                new ArrayList<>(),
                0,
                0,
                "",
                "",
                DefaultFundMappingStatus.CREATED);
    }
}
