package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.text.Text;

/** A standalone price score. Its code is unique within a tenant. */
public final class StandalonePriceScore {
    private String code;
    private String title;
    private final double rate;
    private double principal;
    private final String locale;
    private StandalonePriceScoreStatus status;

    public StandalonePriceScore(
            String code,
            String title,
            double rate,
            double principal,
            String locale,
            StandalonePriceScoreStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.principal = principal;
        this.locale = locale;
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

    public double getRate() {
        return rate;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getLocale() {
        return locale;
    }

    public StandalonePriceScoreStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StandalonePriceScoreStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == StandalonePriceScoreStatus.IN_PROGRESS || next == StandalonePriceScoreStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == StandalonePriceScoreStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveVolume() {
        return Math.round(principal * rate * 100.0) / 100.0;
    }

    public StandalonePriceScore copy() {
        return new StandalonePriceScore(code, title, rate, principal, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
