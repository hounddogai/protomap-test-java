package com.acme.finance.cashmgmt.sweep.policy;

/** How screens and exports show a adaptive sweep policy. */
public record AdaptiveSweepPolicyView(
        String codeText,
        String label,
        String amount,
        String limitText,
        String phone,
        String capacity,
        String attempts,
        String statusLabel) {}
