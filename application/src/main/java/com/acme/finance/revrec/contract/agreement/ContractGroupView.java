package com.acme.finance.revrec.contract.agreement;

/** How screens and exports show a contract group. */
public record ContractGroupView(String code, String labelText, String taxRate, String discount, String statusLabel) {}
