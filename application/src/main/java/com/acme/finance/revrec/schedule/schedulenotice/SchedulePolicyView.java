package com.acme.finance.revrec.schedule.schedulenotice;

/** How screens and exports show a schedule policy. */
public record SchedulePolicyView(String code, String nameText, String startsAt, String phone, String statusLabel) {}
