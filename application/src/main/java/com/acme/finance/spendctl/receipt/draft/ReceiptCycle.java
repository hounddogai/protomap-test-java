package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.text.Text;

/** A receipt cycle as the receipt team keeps it. */
public final class ReceiptCycle {
    private final String code;
    private final String label;
    private final boolean visible;
    private final double ceiling;
    private final double interestRate;
    private final double margin;
    private ReceiptCycleStatus status;

    public ReceiptCycle(
            String code,
            String label,
            boolean visible,
            double ceiling,
            double interestRate,
            double margin,
            ReceiptCycleStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.ceiling = ceiling;
        this.interestRate = interestRate;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getMargin() {
        return margin;
    }

    public ReceiptCycleStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptCycleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ReceiptCycleStatus.WARMING || next == ReceiptCycleStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ReceiptCycleStatus.DRAINING || next == ReceiptCycleStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReceiptCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "receipt cycle", code);
    }

    public double weightedTotal() {
        return Math.round((interestRate - ceiling) * 100.0) / 100.0;
    }

    public ReceiptCycle copy() {
        return new ReceiptCycle(code, label, visible, ceiling, interestRate, margin, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
