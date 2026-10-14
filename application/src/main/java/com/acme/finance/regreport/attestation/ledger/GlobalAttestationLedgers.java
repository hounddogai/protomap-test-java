package com.acme.finance.regreport.attestation.ledger;

public final class GlobalAttestationLedgers {
    private GlobalAttestationLedgers() {}

    /** Starts a global attestation ledger in status requested. */
    public static GlobalAttestationLedger newGlobalAttestationLedger(String code, String name) {
        return new GlobalAttestationLedger(code, name, 0, "", "", 0, GlobalAttestationLedgerStatus.REQUESTED);
    }
}
