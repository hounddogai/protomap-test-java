package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.text.Text;

/** The record of a strict receipt exception and its current status. */
public final class StrictReceiptException {
    private final String code;
    private String name;
    private double score;
    private final String externalRef;
    private int endsAt;
    private StrictReceiptExceptionStatus status;

    public StrictReceiptException(
            String code,
            String name,
            double score,
            String externalRef,
            int endsAt,
            StrictReceiptExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.externalRef = externalRef;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public StrictReceiptExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(StrictReceiptExceptionStatus status) {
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

    public boolean canMoveTo(StrictReceiptExceptionStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == StrictReceiptExceptionStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(StrictReceiptExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict receipt exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "strict receipt exception", code);
    }

    public double adjustedTotal() {
        return Math.round((score + (double) endsAt) * 100.0) / 100.0;
    }

    public StrictReceiptException copy() {
        return new StrictReceiptException(code, name, score, externalRef, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
