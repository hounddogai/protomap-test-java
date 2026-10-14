package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.text.Text;

/** One legacy allocation exception, with what the planners need to act on it. */
public final class LegacyAllocationException {
    private final String code;
    private final String label;
    private final int limit;
    private final double approvalLimit;
    private final double rate;
    private LegacyAllocationExceptionStatus status;

    public LegacyAllocationException(
            String code,
            String label,
            int limit,
            double approvalLimit,
            double rate,
            LegacyAllocationExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.approvalLimit = approvalLimit;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getLimit() {
        return limit;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getRate() {
        return rate;
    }

    public LegacyAllocationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAllocationExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyAllocationExceptionStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LegacyAllocationExceptionStatus.GRANTED;
            }
            case GRANTED -> {
                return next == LegacyAllocationExceptionStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyAllocationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy allocation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedLoad() {
        return Math.round(((double) limit - rate) * 100.0) / 100.0;
    }

    public LegacyAllocationException copy() {
        return new LegacyAllocationException(code, label, limit, approvalLimit, rate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
