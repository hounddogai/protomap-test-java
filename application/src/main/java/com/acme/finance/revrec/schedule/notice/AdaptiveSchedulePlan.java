package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive schedule plan and its current status. */
public final class AdaptiveSchedulePlan {
    private String code;
    private String name;
    private final double rate;
    private int valueDate;
    private double principal;
    private final String segment;
    private final boolean active;
    private String currency;
    private final int graceDays;
    private final String source;
    private final String timezone;
    private AdaptiveSchedulePlanStatus status;

    public AdaptiveSchedulePlan(
            String code,
            String name,
            double rate,
            int valueDate,
            double principal,
            String segment,
            boolean active,
            String currency,
            int graceDays,
            String source,
            String timezone,
            AdaptiveSchedulePlanStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.valueDate = valueDate;
        this.principal = principal;
        this.segment = segment;
        this.active = active;
        this.currency = currency;
        this.graceDays = graceDays;
        this.source = source;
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

    public double getRate() {
        return rate;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isActive() {
        return active;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSource() {
        return source;
    }

    public String getTimezone() {
        return timezone;
    }

    public AdaptiveSchedulePlanStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveSchedulePlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveSchedulePlanStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AdaptiveSchedulePlanStatus.RESOLVED || next == AdaptiveSchedulePlanStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == AdaptiveSchedulePlanStatus.REOPENED || next == AdaptiveSchedulePlanStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == AdaptiveSchedulePlanStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveSchedulePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive schedule plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netValue() {
        return Math.round((double) graceDays * rate * 100.0) / 100.0;
    }

    public AdaptiveSchedulePlan copy() {
        return new AdaptiveSchedulePlan(
                code,
                name,
                rate,
                valueDate,
                principal,
                segment,
                active,
                currency,
                graceDays,
                source,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
