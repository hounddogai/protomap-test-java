package com.acme.finance.regreport.validation.group;

/** How screens and exports show a validation group. */
public record ValidationGroupView(String code, String name, String ceiling, String archived, String statusLabel) {}
