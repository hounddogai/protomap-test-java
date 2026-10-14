package com.acme.finance.revrec.contract.agreement;

public final class ContractSegments {
    private ContractSegments() {}

    /** Starts a contract segment in status requested. */
    public static ContractSegment newContractSegment(String code, String label) {
        return new ContractSegment(code, label, 0.0, 0, 0, 0, 0, 0, ContractSegmentStatus.REQUESTED);
    }
}
