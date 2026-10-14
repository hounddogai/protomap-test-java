package com.acme.finance.regreport.submission.window;

import com.acme.finance.kit.text.Text;

/** A submission exception as the submission team keeps it. */
public final class SubmissionException {
    private final String code;
    private String title;
    private String externalRef;
    private int updatedAt;
    private final double taxRate;
    private SubmissionExceptionStatus status;

    public SubmissionException(
            String code,
            String title,
            String externalRef,
            int updatedAt,
            double taxRate,
            SubmissionExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.updatedAt = updatedAt;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public SubmissionExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionExceptionStatus status) {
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

    public boolean canMoveTo(SubmissionExceptionStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == SubmissionExceptionStatus.GRANTED || next == SubmissionExceptionStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == SubmissionExceptionStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "submission exception", code);
    }

    public double weightedLoad() {
        return Math.round(((double) updatedAt - taxRate) * 100.0) / 100.0;
    }

    public SubmissionException copy() {
        return new SubmissionException(code, title, externalRef, updatedAt, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
