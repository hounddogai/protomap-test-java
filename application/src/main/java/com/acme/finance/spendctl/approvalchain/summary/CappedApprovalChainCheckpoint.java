package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.text.Text;

/** The record of a capped approval chain checkpoint and its current status. */
public final class CappedApprovalChainCheckpoint {
    private final String code;
    private final String label;
    private final int attempts;
    private final int bookingDate;
    private final int batchSize;
    private final double taxRate;
    private final double amount;
    private final int tenorDays;
    private final double interestRate;
    private CappedApprovalChainCheckpointStatus status;

    public CappedApprovalChainCheckpoint(
            String code,
            String label,
            int attempts,
            int bookingDate,
            int batchSize,
            double taxRate,
            double amount,
            int tenorDays,
            double interestRate,
            CappedApprovalChainCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.bookingDate = bookingDate;
        this.batchSize = batchSize;
        this.taxRate = taxRate;
        this.amount = amount;
        this.tenorDays = tenorDays;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getAmount() {
        return amount;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public CappedApprovalChainCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(CappedApprovalChainCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedApprovalChainCheckpointStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == CappedApprovalChainCheckpointStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CappedApprovalChainCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped approval chain checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedValue() {
        return Math.round((double) batchSize * (double) bookingDate * 100.0) / 100.0;
    }

    public CappedApprovalChainCheckpoint copy() {
        return new CappedApprovalChainCheckpoint(
                code,
                label,
                attempts,
                bookingDate,
                batchSize,
                taxRate,
                amount,
                tenorDays,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
