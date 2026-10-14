package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.text.Text;

/** One receipt variance, with what the planners need to act on it. */
public final class ReceiptVariance {
    private String code;
    private String label;
    private int capacity;
    private final boolean visible;
    private final String ledgerCode;
    private double ratio;
    private ReceiptVarianceStatus status;

    public ReceiptVariance(
            String code,
            String label,
            int capacity,
            boolean visible,
            String ledgerCode,
            double ratio,
            ReceiptVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.visible = visible;
        this.ledgerCode = ledgerCode;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public ReceiptVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptVarianceStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ReceiptVarianceStatus.ACTIVE || next == ReceiptVarianceStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == ReceiptVarianceStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReceiptVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "receipt variance", code);
    }

    public double weightedExposure() {
        return Math.round((ratio + (double) capacity) * 100.0) / 100.0;
    }

    public ReceiptVariance copy() {
        return new ReceiptVariance(code, label, capacity, visible, ledgerCode, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
