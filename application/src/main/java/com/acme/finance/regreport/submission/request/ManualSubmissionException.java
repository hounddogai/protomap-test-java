package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.text.Text;

/** A manual submission exception. Its code is unique within a tenant. */
public final class ManualSubmissionException {
    private final String code;
    private final String title;
    private final String unit;
    private final double rate;
    private final double ceiling;
    private ManualSubmissionExceptionStatus status;

    public ManualSubmissionException(
            String code,
            String title,
            String unit,
            double rate,
            double ceiling,
            ManualSubmissionExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.unit = unit;
        this.rate = rate;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }

    public double getRate() {
        return rate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public ManualSubmissionExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(ManualSubmissionExceptionStatus status) {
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

    public boolean canMoveTo(ManualSubmissionExceptionStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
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
                return next == ManualSubmissionExceptionStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ManualSubmissionExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual submission exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netLoad() {
        return Math.round(ceiling * rate * 100.0) / 100.0;
    }

    public ManualSubmissionException copy() {
        return new ManualSubmissionException(code, title, unit, rate, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
