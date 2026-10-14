package com.acme.finance.fpna.allocation.plan;

/** How screens and exports show a allocation policy. */
public record AllocationPolicyView(String code, String labelText, String budget, String principal, String statusLabel) {}
