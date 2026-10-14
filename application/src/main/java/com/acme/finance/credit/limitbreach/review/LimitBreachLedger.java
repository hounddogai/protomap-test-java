package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.text.Text;

/** One limit breach ledger, with what the planners need to act on it. */
public final class LimitBreachLedger {
    private final String code;
    private String label;
    private String timezone;
    private final String title;
    private double rate;
    private final boolean active;
    private final boolean visible;
    private final String entityCode;
    private LimitBreachLedgerStatus status;

    public LimitBreachLedger(
            String code,
            String label,
            String timezone,
            String title,
            double rate,
            boolean active,
            boolean visible,
            String entityCode,
            LimitBreachLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.title = title;
        this.rate = rate;
        this.active = active;
        this.visible = visible;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public LimitBreachLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachLedgerStatus status) {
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

    public boolean canMoveTo(LimitBreachLedgerStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == LimitBreachLedgerStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return rate;
    }

    public LimitBreachLedger copy() {
        return new LimitBreachLedger(code, label, timezone, title, rate, active, visible, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
