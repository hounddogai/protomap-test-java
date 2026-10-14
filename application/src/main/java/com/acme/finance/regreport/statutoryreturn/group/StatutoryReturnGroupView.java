package com.acme.finance.regreport.statutoryreturn.group;

/** How screens and exports show a statutory return group. */
public record StatutoryReturnGroupView(
        String code,
        String label,
        String glAccount,
        String channel,
        String phone,
        String ratioText,
        String graceDaysText,
        String quantity,
        String windowDays,
        String priority,
        String minimum,
        String statusLabel) {}
