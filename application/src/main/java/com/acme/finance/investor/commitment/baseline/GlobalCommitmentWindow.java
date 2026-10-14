package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.text.Text;

/** A global commitment window. Its code is unique within a tenant. */
public final class GlobalCommitmentWindow {
    private String code;
    private String title;
    private final int quantity;
    private String externalRef;
    private double ceiling;
    private final int attempts;
    private final int limit;
    private String locale;
    private final String entityCode;
    private GlobalCommitmentWindowStatus status;

    public GlobalCommitmentWindow(
            String code,
            String title,
            int quantity,
            String externalRef,
            double ceiling,
            int attempts,
            int limit,
            String locale,
            String entityCode,
            GlobalCommitmentWindowStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.externalRef = externalRef;
        this.ceiling = ceiling;
        this.attempts = attempts;
        this.limit = limit;
        this.locale = locale;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getLimit() {
        return limit;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public GlobalCommitmentWindowStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalCommitmentWindowStatus status) {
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

    public boolean canMoveTo(GlobalCommitmentWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == GlobalCommitmentWindowStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == GlobalCommitmentWindowStatus.SUSPENDED || next == GlobalCommitmentWindowStatus.CLOSED;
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

    public void moveTo(GlobalCommitmentWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global commitment window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netValue() {
        return Math.round((double) quantity * (double) attempts * 100.0) / 100.0;
    }

    public GlobalCommitmentWindow copy() {
        return new GlobalCommitmentWindow(
                code,
                title,
                quantity,
                externalRef,
                ceiling,
                attempts,
                limit,
                locale,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
