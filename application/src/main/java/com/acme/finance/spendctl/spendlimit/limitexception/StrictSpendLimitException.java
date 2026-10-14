package com.acme.finance.spendctl.spendlimit.limitexception;

import com.acme.finance.kit.text.Text;

/** One strict spend limit exception, with what the planners need to act on it. */
public final class StrictSpendLimitException {
    private String code;
    private String label;
    private final double interestRate;
    private final double margin;
    private final boolean archived;
    private StrictSpendLimitExceptionStatus status;

    public StrictSpendLimitException(
            String code,
            String label,
            double interestRate,
            double margin,
            boolean archived,
            StrictSpendLimitExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.margin = margin;
        this.archived = archived;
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

    public double getInterestRate() {
        return interestRate;
    }

    public double getMargin() {
        return margin;
    }

    public boolean isArchived() {
        return archived;
    }

    public StrictSpendLimitExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(StrictSpendLimitExceptionStatus status) {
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

    public boolean canMoveTo(StrictSpendLimitExceptionStatus next) {
        switch (status) {
            case NEW -> {
                return next == StrictSpendLimitExceptionStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == StrictSpendLimitExceptionStatus.FAILED;
            }
            case DONE -> {
                return next == StrictSpendLimitExceptionStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(StrictSpendLimitExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict spend limit exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((margin + interestRate) * 100.0) / 100.0;
    }

    public StrictSpendLimitException copy() {
        return new StrictSpendLimitException(code, label, interestRate, margin, archived, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
