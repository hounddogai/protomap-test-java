package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.text.Text;

/** A payment schedule forecast as the payment schedule team keeps it. */
public final class PaymentScheduleForecast {
    private final String code;
    private final String name;
    private final boolean visible;
    private final boolean pinned;
    private final String timezone;
    private final double amount;
    private final String currency;
    private PaymentScheduleForecastStatus status;

    public PaymentScheduleForecast(
            String code,
            String name,
            boolean visible,
            boolean pinned,
            String timezone,
            double amount,
            String currency,
            PaymentScheduleForecastStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.pinned = pinned;
        this.timezone = timezone;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public PaymentScheduleForecastStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleForecastStatus status) {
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

    public boolean canMoveTo(PaymentScheduleForecastStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == PaymentScheduleForecastStatus.REOPENED || next == PaymentScheduleForecastStatus.ARCHIVED;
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
                return next == PaymentScheduleForecastStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "payment schedule forecast", code);
    }

    public double measuredValue() {
        return amount;
    }

    public PaymentScheduleForecast copy() {
        return new PaymentScheduleForecast(code, name, visible, pinned, timezone, amount, currency, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
