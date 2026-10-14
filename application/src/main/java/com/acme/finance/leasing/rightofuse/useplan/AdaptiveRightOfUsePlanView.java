package com.acme.finance.leasing.rightofuse.useplan;

/** How screens and exports show a adaptive right of use plan. */
public record AdaptiveRightOfUsePlanView(
        String code,
        String titleText,
        String name,
        String rate,
        String discount,
        String limitText,
        String statusLabel) {}
