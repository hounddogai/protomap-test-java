package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.text.Text;

/** A batched validation threshold as the validation team keeps it. */
public final class BatchedValidationThreshold {
    private final String code;
    private final String title;
    private final String ledgerCode;
    private final double ceiling;
    private final double interestRate;
    private final double margin;
    private BatchedValidationThresholdStatus status;

    public BatchedValidationThreshold(
            String code,
            String title,
            String ledgerCode,
            double ceiling,
            double interestRate,
            double margin,
            BatchedValidationThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.ceiling = ceiling;
        this.interestRate = interestRate;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLedgerCode() {
        return ledgerCode;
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

    public BatchedValidationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedValidationThresholdStatus status) {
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

    public boolean canMoveTo(BatchedValidationThresholdStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == BatchedValidationThresholdStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == BatchedValidationThresholdStatus.SUSPENDED;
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

    public void moveTo(BatchedValidationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched validation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "batched validation threshold", code);
    }

    public double effectiveTotal() {
        return Math.round(interestRate * margin * 100.0) / 100.0;
    }

    public BatchedValidationThreshold copy() {
        return new BatchedValidationThreshold(code, title, ledgerCode, ceiling, interestRate, margin, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
