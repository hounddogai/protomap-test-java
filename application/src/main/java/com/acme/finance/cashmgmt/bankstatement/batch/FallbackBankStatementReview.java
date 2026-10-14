package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.text.Text;

/** A fallback bank statement review as the bank statement team keeps it. */
public final class FallbackBankStatementReview {
    private final String code;
    private final String label;
    private int endsAt;
    private final double fxRate;
    private final double minimum;
    private final String summary;
    private FallbackBankStatementReviewStatus status;

    public FallbackBankStatementReview(
            String code,
            String label,
            int endsAt,
            double fxRate,
            double minimum,
            String summary,
            FallbackBankStatementReviewStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.fxRate = fxRate;
        this.minimum = minimum;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getSummary() {
        return summary;
    }

    public FallbackBankStatementReviewStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackBankStatementReviewStatus status) {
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

    public boolean canMoveTo(FallbackBankStatementReviewStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FallbackBankStatementReviewStatus.PENDING || next == FallbackBankStatementReviewStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == FallbackBankStatementReviewStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(FallbackBankStatementReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback bank statement review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netExposure() {
        return Math.round((minimum + fxRate) * 100.0) / 100.0;
    }

    public FallbackBankStatementReview copy() {
        return new FallbackBankStatementReview(code, label, endsAt, fxRate, minimum, summary, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
