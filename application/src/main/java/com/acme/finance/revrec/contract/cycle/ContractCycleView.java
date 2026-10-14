package com.acme.finance.revrec.contract.cycle;

/** How screens and exports show a contract cycle. */
public record ContractCycleView(
        String codeText,
        String label,
        String sequenceText,
        String activeText,
        String windowDays,
        String durationMinutes,
        String interestRate,
        String budget,
        String priorityText,
        String statusLabel) {}
