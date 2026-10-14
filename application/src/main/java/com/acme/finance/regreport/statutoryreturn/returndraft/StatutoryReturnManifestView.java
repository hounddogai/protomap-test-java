package com.acme.finance.regreport.statutoryreturn.returndraft;

/** How screens and exports show a statutory return manifest. */
public record StatutoryReturnManifestView(
        String codeText,
        String label,
        String glAccountText,
        String active,
        String principalText,
        String statusLabel) {}
