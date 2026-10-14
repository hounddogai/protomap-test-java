package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;

public final class LenientContractVariances {
    private LenientContractVariances() {}

    /** Starts a lenient contract variance in status draft. */
    public static LenientContractVariance newLenientContractVariance(String code, String title) {
        return new LenientContractVariance(
                code,
                title,
                new ArrayList<>(),
                0.0,
                0.0,
                false,
                "",
                0,
                0,
                0.0,
                0,
                LenientContractVarianceStatus.DRAFT);
    }
}
