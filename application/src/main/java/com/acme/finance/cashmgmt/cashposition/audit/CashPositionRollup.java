package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.kit.text.Text;

/** A cash position rollup as the cash position team keeps it. */
public final class CashPositionRollup {
    private String code;
    private String name;
    private String locale;
    private int limit;
    private String timezone;
    private CashPositionRollupStatus status;

    public CashPositionRollup(
            String code,
            String name,
            String locale,
            int limit,
            String timezone,
            CashPositionRollupStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.limit = limit;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public CashPositionRollupStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CashPositionRollupStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CashPositionRollupStatus.VALIDATED || next == CashPositionRollupStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CashPositionRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return (double) limit;
    }

    public CashPositionRollup copy() {
        return new CashPositionRollup(code, name, locale, limit, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
