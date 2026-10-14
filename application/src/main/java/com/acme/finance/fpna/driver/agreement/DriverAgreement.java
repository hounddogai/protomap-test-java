package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a driver agreement and its current status. */
public final class DriverAgreement {
    private final String code;
    private final String title;
    private final double budget;
    private final String ownerId;
    private final double fxRate;
    private final boolean pinned;
    private final String entityCode;
    private final int attempts;
    private DriverAgreementStatus status;

    public DriverAgreement(
            String code,
            String title,
            double budget,
            String ownerId,
            double fxRate,
            boolean pinned,
            String entityCode,
            int attempts,
            DriverAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.ownerId = ownerId;
        this.fxRate = fxRate;
        this.pinned = pinned;
        this.entityCode = entityCode;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getFxRate() {
        return fxRate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getAttempts() {
        return attempts;
    }

    public DriverAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(DriverAgreementStatus status) {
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

    public boolean canMoveTo(DriverAgreementStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(DriverAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "driver agreement", code);
    }

    public double effectiveVolume() {
        return Math.round((double) attempts * budget * 100.0) / 100.0;
    }

    public DriverAgreement copy() {
        return new DriverAgreement(code, title, budget, ownerId, fxRate, pinned, entityCode, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
