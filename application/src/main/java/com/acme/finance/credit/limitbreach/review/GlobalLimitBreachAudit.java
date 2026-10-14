package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.text.Text;

/** A global limit breach audit. Its code is unique within a tenant. */
public final class GlobalLimitBreachAudit {
    private final String code;
    private final String name;
    private String entityCode;
    private final String country;
    private int tenorDays;
    private GlobalLimitBreachAuditStatus status;

    public GlobalLimitBreachAudit(
            String code,
            String name,
            String entityCode,
            String country,
            int tenorDays,
            GlobalLimitBreachAuditStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.country = country;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getCountry() {
        return country;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public GlobalLimitBreachAuditStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalLimitBreachAuditStatus status) {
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

    public boolean canMoveTo(GlobalLimitBreachAuditStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == GlobalLimitBreachAuditStatus.REVOKED || next == GlobalLimitBreachAuditStatus.EXPIRED;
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

    public void moveTo(GlobalLimitBreachAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global limit breach audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global limit breach audit", code);
    }

    public double measuredValue() {
        return (double) tenorDays;
    }

    public GlobalLimitBreachAudit copy() {
        return new GlobalLimitBreachAudit(code, name, entityCode, country, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
