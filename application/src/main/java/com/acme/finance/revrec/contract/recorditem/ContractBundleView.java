package com.acme.finance.revrec.contract.recorditem;

/** How screens and exports show a contract bundle. */
public record ContractBundleView(
        String code,
        String name,
        String revision,
        String activeText,
        String timezone,
        String phone,
        String currencyText,
        String statusLabel) {}
