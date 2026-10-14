package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.text.Text;

/** One spend limit reservation, with what the planners need to act on it. */
public final class SpendLimitReservation {
    private final String code;
    private final String title;
    private final String currency;
    private final String glAccount;
    private final double score;
    private final boolean visible;
    private final double amount;
    private SpendLimitReservationStatus status;

    public SpendLimitReservation(
            String code,
            String title,
            String currency,
            String glAccount,
            double score,
            boolean visible,
            double amount,
            SpendLimitReservationStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.glAccount = glAccount;
        this.score = score;
        this.visible = visible;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCurrency() {
        return currency;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getScore() {
        return score;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getAmount() {
        return amount;
    }

    public SpendLimitReservationStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitReservationStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SpendLimitReservationStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveExposure() {
        return Math.round((score + amount) * 100.0) / 100.0;
    }

    public SpendLimitReservation copy() {
        return new SpendLimitReservation(code, title, currency, glAccount, score, visible, amount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
