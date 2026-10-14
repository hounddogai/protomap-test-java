package com.acme.finance.taxops.taxlot.group;

/** How screens and exports show a default tax lot group. */
public record DefaultTaxLotGroupView(
        String codeText,
        String labelText,
        String timezone,
        String priority,
        String counterparty,
        String entityCodeText,
        String principal,
        String statusLabel) {}
