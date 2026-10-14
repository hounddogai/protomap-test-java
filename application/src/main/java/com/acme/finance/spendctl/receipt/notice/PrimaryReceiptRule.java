package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.text.Text;

/** The record of a primary receipt rule and its current status. */
public final class PrimaryReceiptRule {
    private String code;
    private String name;
    private final String ledgerCode;
    private final int sequence;
    private int tenorDays;
    private PrimaryReceiptRuleStatus status;

    public PrimaryReceiptRule(
            String code,
            String name,
            String ledgerCode,
            int sequence,
            int tenorDays,
            PrimaryReceiptRuleStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.sequence = sequence;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getSequence() {
        return sequence;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public PrimaryReceiptRuleStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryReceiptRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryReceiptRuleStatus next) {
        switch (status) {
            case NEW -> {
                return next == PrimaryReceiptRuleStatus.RUNNING;
            }
            case QUEUED -> {
                return next == PrimaryReceiptRuleStatus.RUNNING || next == PrimaryReceiptRuleStatus.DONE;
            }
            case RUNNING -> {
                return next == PrimaryReceiptRuleStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryReceiptRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary receipt rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedVolume() {
        return Math.round(((double) sequence + (double) tenorDays) * 100.0) / 100.0;
    }

    public PrimaryReceiptRule copy() {
        return new PrimaryReceiptRule(code, name, ledgerCode, sequence, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
