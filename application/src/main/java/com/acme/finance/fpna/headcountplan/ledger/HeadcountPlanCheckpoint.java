package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.text.Text;

/** One headcount plan checkpoint, with what the planners need to act on it. */
public final class HeadcountPlanCheckpoint {
    private final String code;
    private final String name;
    private final double interestRate;
    private final int attempts;
    private final String locale;
    private final String currency;
    private HeadcountPlanCheckpointStatus status;

    public HeadcountPlanCheckpoint(
            String code,
            String name,
            double interestRate,
            int attempts,
            String locale,
            String currency,
            HeadcountPlanCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.attempts = attempts;
        this.locale = locale;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getLocale() {
        return locale;
    }

    public String getCurrency() {
        return currency;
    }

    public HeadcountPlanCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanCheckpointStatus status) {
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

    public boolean canMoveTo(HeadcountPlanCheckpointStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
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
                return next == HeadcountPlanCheckpointStatus.SUSPENDED || next == HeadcountPlanCheckpointStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == HeadcountPlanCheckpointStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "headcount plan checkpoint", code);
    }

    public double projectedLoad() {
        return Math.round((interestRate - (double) attempts) * 100.0) / 100.0;
    }

    public HeadcountPlanCheckpoint copy() {
        return new HeadcountPlanCheckpoint(code, name, interestRate, attempts, locale, currency, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
