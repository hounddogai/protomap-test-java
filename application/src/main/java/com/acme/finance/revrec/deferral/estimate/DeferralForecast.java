package com.acme.finance.revrec.deferral.estimate;

import com.acme.finance.kit.text.Text;

/** A deferral forecast as the deferral team keeps it. */
public final class DeferralForecast {
    private String code;
    private String label;
    private final String locale;
    private int quantity;
    private final String counterparty;
    private final String channel;
    private final String name;
    private final String country;
    private final int durationMinutes;
    private final double ceiling;
    private DeferralForecastStatus status;

    public DeferralForecast(
            String code,
            String label,
            String locale,
            int quantity,
            String counterparty,
            String channel,
            String name,
            String country,
            int durationMinutes,
            double ceiling,
            DeferralForecastStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.quantity = quantity;
        this.counterparty = counterparty;
        this.channel = channel;
        this.name = name;
        this.country = country;
        this.durationMinutes = durationMinutes;
        this.ceiling = ceiling;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLocale() {
        return locale;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getChannel() {
        return channel;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getCeiling() {
        return ceiling;
    }

    public DeferralForecastStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralForecastStatus status) {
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

    public boolean canMoveTo(DeferralForecastStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == DeferralForecastStatus.IN_PROGRESS || next == DeferralForecastStatus.COMPLETED;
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
                return next == DeferralForecastStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DeferralForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round(((double) quantity + (double) durationMinutes) * 100.0) / 100.0;
    }

    public DeferralForecast copy() {
        return new DeferralForecast(
                code,
                label,
                locale,
                quantity,
                counterparty,
                channel,
                name,
                country,
                durationMinutes,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
