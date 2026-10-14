package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.text.Text;

/** A capped credit line override as the credit line team keeps it. */
public final class CappedCreditLineOverride {
    private final String code;
    private final String label;
    private final String fiscalPeriod;
    private final int retries;
    private final String phone;
    private final String unit;
    private final boolean approved;
    private CappedCreditLineOverrideStatus status;

    public CappedCreditLineOverride(
            String code,
            String label,
            String fiscalPeriod,
            int retries,
            String phone,
            String unit,
            boolean approved,
            CappedCreditLineOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.retries = retries;
        this.phone = phone;
        this.unit = unit;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getRetries() {
        return retries;
    }

    public String getPhone() {
        return phone;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isApproved() {
        return approved;
    }

    public CappedCreditLineOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(CappedCreditLineOverrideStatus status) {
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

    public boolean canMoveTo(CappedCreditLineOverrideStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CappedCreditLineOverrideStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CappedCreditLineOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped credit line override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) retries;
    }

    public CappedCreditLineOverride copy() {
        return new CappedCreditLineOverride(code, label, fiscalPeriod, retries, phone, unit, approved, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
