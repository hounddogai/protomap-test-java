package com.acme.finance.revrec.contract.forecast;

public final class ContractReservations {
    private ContractReservations() {}

    /** Starts a contract reservation in status new. */
    public static ContractReservation newContractReservation(String code, String title) {
        return new ContractReservation(code, title, 0, "", 0.0, ContractReservationStatus.NEW);
    }
}
