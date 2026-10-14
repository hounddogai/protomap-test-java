package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.text.Text;

/** A driver summary. Its code is unique within a tenant. */
public final class DriverSummary {
    private final String code;
    private final String name;
    private final boolean visible;
    private final String currency;
    private final double rate;
    private final double floorValue;
    private final boolean approved;
    private DriverSummaryStatus status;

    public DriverSummary(
            String code,
            String name,
            boolean visible,
            String currency,
            double rate,
            double floorValue,
            boolean approved,
            DriverSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.currency = currency;
        this.rate = rate;
        this.floorValue = floorValue;
        this.approved = approved;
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

    public String getCurrency() {
        return currency;
    }

    public double getRate() {
        return rate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isApproved() {
        return approved;
    }

    public DriverSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(DriverSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DriverSummaryStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == DriverSummaryStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DriverSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "driver summary", code);
    }

    public double adjustedVolume() {
        return Math.round(rate * floorValue * 100.0) / 100.0;
    }

    public DriverSummary copy() {
        return new DriverSummary(code, name, visible, currency, rate, floorValue, approved, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
