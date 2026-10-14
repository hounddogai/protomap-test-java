package com.acme.finance.investor.commitment.commitmenttarget;

import com.acme.finance.kit.text.Text;

/** One batched commitment target, with what the planners need to act on it. */
public final class BatchedCommitmentTarget {
    private final String code;
    private final String title;
    private final String invoiceRef;
    private final double ceiling;
    private int endsAt;
    private final String locale;
    private BatchedCommitmentTargetStatus status;

    public BatchedCommitmentTarget(
            String code,
            String title,
            String invoiceRef,
            double ceiling,
            int endsAt,
            String locale,
            BatchedCommitmentTargetStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.ceiling = ceiling;
        this.endsAt = endsAt;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getLocale() {
        return locale;
    }

    public BatchedCommitmentTargetStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCommitmentTargetStatus status) {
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

    public boolean canMoveTo(BatchedCommitmentTargetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == BatchedCommitmentTargetStatus.DONE || next == BatchedCommitmentTargetStatus.FAILED;
            }
            case DONE -> {
                return next == BatchedCommitmentTargetStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(BatchedCommitmentTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched commitment target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netValue() {
        return Math.round(((double) endsAt - ceiling) * 100.0) / 100.0;
    }

    public BatchedCommitmentTarget copy() {
        return new BatchedCommitmentTarget(code, title, invoiceRef, ceiling, endsAt, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
