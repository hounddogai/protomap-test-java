package com.acme.finance.revrec.contract.agreement;

public final class ContractExceptions {
    private ContractExceptions() {}

    /** Starts a contract exception in status planned. */
    public static ContractException newContractException(String code, String name) {
        return new ContractException(code, name, 0, 0, 0.0, ContractExceptionStatus.PLANNED);
    }
}
