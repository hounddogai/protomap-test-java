package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.text.Text;

/** The record of a limit breach entry and its current status. */
public final class LimitBreachEntry {
    private final String code;
    private final String name;
    private final double taxRate;
    private final String currency;
    private final double exposure;
    private final String phone;
    private final int valueDate;
    private LimitBreachEntryStatus status;

    public LimitBreachEntry(
            String code,
            String name,
            double taxRate,
            String currency,
            double exposure,
            String phone,
            int valueDate,
            LimitBreachEntryStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.currency = currency;
        this.exposure = exposure;
        this.phone = phone;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCurrency() {
        return currency;
    }

    public double getExposure() {
        return exposure;
    }

    public String getPhone() {
        return phone;
    }

    public int getValueDate() {
        return valueDate;
    }

    public LimitBreachEntryStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachEntryStatus status) {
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

    public boolean canMoveTo(LimitBreachEntryStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == LimitBreachEntryStatus.WITHDRAWN;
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

    public void moveTo(LimitBreachEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveLoad() {
        return Math.round((exposure - taxRate) * 100.0) / 100.0;
    }

    public LimitBreachEntry copy() {
        return new LimitBreachEntry(code, name, taxRate, currency, exposure, phone, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
