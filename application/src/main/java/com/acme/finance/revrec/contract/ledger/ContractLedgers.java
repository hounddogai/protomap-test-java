package com.acme.finance.revrec.contract.ledger;

public final class ContractLedgers {
    private ContractLedgers() {}

    /** Starts a contract ledger in status planned. */
    public static ContractLedger newContractLedger(String code, String title) {
        return new ContractLedger(code, title, 0, "", 0, 0.0, "", 0.0, "", ContractLedgerStatus.PLANNED);
    }
}
