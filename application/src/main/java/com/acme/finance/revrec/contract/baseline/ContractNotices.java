package com.acme.finance.revrec.contract.baseline;

public final class ContractNotices {
    private ContractNotices() {}

    /** Starts a contract notice in status new. */
    public static ContractNotice newContractNotice(String code, String name) {
        return new ContractNotice(code, name, "", 0.0, "", ContractNoticeStatus.NEW);
    }
}
