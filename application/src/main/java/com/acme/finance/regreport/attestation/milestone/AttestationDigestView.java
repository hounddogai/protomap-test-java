package com.acme.finance.regreport.attestation.milestone;

/** How screens and exports show a attestation digest. */
public record AttestationDigestView(
        String codeText,
        String titleText,
        String externalRef,
        String weightText,
        String revisionText,
        String statusLabel) {}
