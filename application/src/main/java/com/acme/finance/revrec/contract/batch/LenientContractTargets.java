package com.acme.finance.revrec.contract.batch;

public final class LenientContractTargets {
    private LenientContractTargets() {}

    /** Starts a lenient contract target in status new. */
    public static LenientContractTarget newLenientContractTarget(String code, String name) {
        return new LenientContractTarget(
                code,
                name,
                "",
                0,
                false,
                "",
                "",
                0,
                "",
                0.0,
                "",
                LenientContractTargetStatus.NEW);
    }
}
