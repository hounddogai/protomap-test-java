package com.acme.finance.leasing.renewal.window;

/** How screens and exports show a renewal window. */
public record RenewalWindowView(String code, String name, String limitText, String rate, String statusLabel) {}
