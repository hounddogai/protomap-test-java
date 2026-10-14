package com.acme.finance.revrec.contract.cycle;

public final class ContractAssignments {
    private ContractAssignments() {}

    /** Starts a contract assignment in status new. */
    public static ContractAssignment newContractAssignment(String code, String label) {
        return new ContractAssignment(code, label, false, "", "", 0.0, "", "", ContractAssignmentStatus.NEW);
    }
}
