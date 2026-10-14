package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.text.Text;

/** A default tax lot group as the tax lot team keeps it. */
public final class DefaultTaxLotGroup {
    private String code;
    private String label;
    private String timezone;
    private final int priority;
    private final String counterparty;
    private final String entityCode;
    private final double principal;
    private DefaultTaxLotGroupStatus status;

    public DefaultTaxLotGroup(
            String code,
            String label,
            String timezone,
            int priority,
            String counterparty,
            String entityCode,
            double principal,
            DefaultTaxLotGroupStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.priority = priority;
        this.counterparty = counterparty;
        this.entityCode = entityCode;
        this.principal = principal;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getPriority() {
        return priority;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getPrincipal() {
        return principal;
    }

    public DefaultTaxLotGroupStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultTaxLotGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultTaxLotGroupStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == DefaultTaxLotGroupStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == DefaultTaxLotGroupStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DefaultTaxLotGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default tax lot group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveValue() {
        return Math.round(principal * (double) priority * 100.0) / 100.0;
    }

    public DefaultTaxLotGroup copy() {
        return new DefaultTaxLotGroup(code, label, timezone, priority, counterparty, entityCode, principal, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
