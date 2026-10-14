package com.acme.finance.investor.nav.tier;

import com.acme.finance.kit.text.Text;

/** One nav baseline, with what the planners need to act on it. */
public final class NavBaseline {
    private String code;
    private final String label;
    private final String locale;
    private double exposure;
    private final String glAccount;
    private final String entityCode;
    private final String source;
    private final String currency;
    private final int graceDays;
    private NavBaselineStatus status;

    public NavBaseline(
            String code,
            String label,
            String locale,
            double exposure,
            String glAccount,
            String entityCode,
            String source,
            String currency,
            int graceDays,
            NavBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.exposure = exposure;
        this.glAccount = glAccount;
        this.entityCode = entityCode;
        this.source = source;
        this.currency = currency;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getSource() {
        return source;
    }

    public String getCurrency() {
        return currency;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public NavBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(NavBaselineStatus status) {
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

    public boolean canMoveTo(NavBaselineStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == NavBaselineStatus.GRANTED || next == NavBaselineStatus.EXPIRED;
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NavBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedVolume() {
        return Math.round((double) graceDays * exposure * 100.0) / 100.0;
    }

    public NavBaseline copy() {
        return new NavBaseline(
                code,
                label,
                locale,
                exposure,
                glAccount,
                entityCode,
                source,
                currency,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
