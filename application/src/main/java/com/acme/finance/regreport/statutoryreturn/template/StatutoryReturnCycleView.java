package com.acme.finance.regreport.statutoryreturn.template;

/** How screens and exports show a statutory return cycle. */
public record StatutoryReturnCycleView(
        String code,
        String name,
        String maximum,
        String counterparty,
        String phoneText,
        String sequenceText,
        String costCenterText,
        String statusLabel) {}
