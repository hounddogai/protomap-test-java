package com.acme.finance.regreport.attestation.ledger;

/** How screens and exports show a global attestation ledger. */
public record GlobalAttestationLedgerView(
        String codeText,
        String nameText,
        String versionText,
        String glAccountText,
        String contactEmail,
        String attempts,
        String statusLabel) {}
