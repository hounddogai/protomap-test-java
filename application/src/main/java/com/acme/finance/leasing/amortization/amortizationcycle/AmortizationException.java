package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.text.Text;

/** One amortization exception, with what the planners need to act on it. */
public final class AmortizationException {
    private final String code;
    private final String label;
    private final String reviewer;
    private final String ledgerCode;
    private final double minimum;
    private int expiresAt;
    private final int attempts;
    private final int createdAt;
    private final double threshold;
    private final int quantity;
    private AmortizationExceptionStatus status;

    public AmortizationException(
            String code,
            String label,
            String reviewer,
            String ledgerCode,
            double minimum,
            int expiresAt,
            int attempts,
            int createdAt,
            double threshold,
            int quantity,
            AmortizationExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.ledgerCode = ledgerCode;
        this.minimum = minimum;
        this.expiresAt = expiresAt;
        this.attempts = attempts;
        this.createdAt = createdAt;
        this.threshold = threshold;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getQuantity() {
        return quantity;
    }

    public AmortizationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationExceptionStatus status) {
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

    public boolean canMoveTo(AmortizationExceptionStatus next) {
        switch (status) {
            case NEW -> {
                return next == AmortizationExceptionStatus.FAILED;
            }
            case QUEUED -> {
                return next == AmortizationExceptionStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == AmortizationExceptionStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AmortizationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedExposure() {
        return Math.round(((double) createdAt - (double) attempts) * 100.0) / 100.0;
    }

    public AmortizationException copy() {
        return new AmortizationException(
                code,
                label,
                reviewer,
                ledgerCode,
                minimum,
                expiresAt,
                attempts,
                createdAt,
                threshold,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
