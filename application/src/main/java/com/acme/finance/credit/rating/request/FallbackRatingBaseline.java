package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.text.Text;

/** The record of a fallback rating baseline and its current status. */
public final class FallbackRatingBaseline {
    private final String code;
    private final String name;
    private final double minimum;
    private final boolean visible;
    private final String locale;
    private int expiresAt;
    private final String counterparty;
    private FallbackRatingBaselineStatus status;

    public FallbackRatingBaseline(
            String code,
            String name,
            double minimum,
            boolean visible,
            String locale,
            int expiresAt,
            String counterparty,
            FallbackRatingBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.visible = visible;
        this.locale = locale;
        this.expiresAt = expiresAt;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getLocale() {
        return locale;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public FallbackRatingBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackRatingBaselineStatus status) {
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

    public boolean canMoveTo(FallbackRatingBaselineStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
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
                return next == FallbackRatingBaselineStatus.FAILED;
            }
            case DONE -> {
                return next == FallbackRatingBaselineStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FallbackRatingBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback rating baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedExposure() {
        return Math.round(((double) expiresAt - minimum) * 100.0) / 100.0;
    }

    public FallbackRatingBaseline copy() {
        return new FallbackRatingBaseline(code, name, minimum, visible, locale, expiresAt, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
