package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.text.Text;

/** The record of a credit line override and its current status. */
public final class CreditLineOverride {
    private final String code;
    private final String label;
    private final String entityCode;
    private final double ratio;
    private final String phone;
    private CreditLineOverrideStatus status;

    public CreditLineOverride(
            String code,
            String label,
            String entityCode,
            double ratio,
            String phone,
            CreditLineOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.ratio = ratio;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getRatio() {
        return ratio;
    }

    public String getPhone() {
        return phone;
    }

    public CreditLineOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineOverrideStatus status) {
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

    public boolean canMoveTo(CreditLineOverrideStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CreditLineOverrideStatus.VALIDATED || next == CreditLineOverrideStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == CreditLineOverrideStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "credit line override", code);
    }

    public double measuredValue() {
        return ratio;
    }

    public CreditLineOverride copy() {
        return new CreditLineOverride(code, label, entityCode, ratio, phone, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
