package com.acme.finance.revrec.contract.recorditem;

public final class ContractRecords {
    private ContractRecords() {}

    /** Starts a contract record in status open. */
    public static ContractRecord newContractRecord(String code, String label) {
        return new ContractRecord(code, label, "", "", "", 0.0, 0.0, "", ContractRecordStatus.OPEN);
    }
}
