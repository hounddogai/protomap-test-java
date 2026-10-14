package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.text.Text;

/** A default tax return agreement as the tax return team keeps it. */
public final class DefaultTaxReturnAgreement {
    private final String code;
    private final String name;
    private final int capacity;
    private final double weight;
    private final int priority;
    private final String currency;
    private final String description;
    private final double approvalLimit;
    private final boolean visible;
    private final String fiscalPeriod;
    private final double floorValue;
    private DefaultTaxReturnAgreementStatus status;

    public DefaultTaxReturnAgreement(
            String code,
            String name,
            int capacity,
            double weight,
            int priority,
            String currency,
            String description,
            double approvalLimit,
            boolean visible,
            String fiscalPeriod,
            double floorValue,
            DefaultTaxReturnAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.weight = weight;
        this.priority = priority;
        this.currency = currency;
        this.description = description;
        this.approvalLimit = approvalLimit;
        this.visible = visible;
        this.fiscalPeriod = fiscalPeriod;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getWeight() {
        return weight;
    }

    public int getPriority() {
        return priority;
    }

    public String getCurrency() {
        return currency;
    }

    public String getDescription() {
        return description;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public DefaultTaxReturnAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultTaxReturnAgreementStatus status) {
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

    public boolean canMoveTo(DefaultTaxReturnAgreementStatus next) {
        switch (status) {
            case OPEN -> {
                return next == DefaultTaxReturnAgreementStatus.RESOLVED || next == DefaultTaxReturnAgreementStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == DefaultTaxReturnAgreementStatus.REOPENED || next == DefaultTaxReturnAgreementStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == DefaultTaxReturnAgreementStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DefaultTaxReturnAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default tax return agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round((approvalLimit + floorValue) * 100.0) / 100.0;
    }

    public DefaultTaxReturnAgreement copy() {
        return new DefaultTaxReturnAgreement(
                code,
                name,
                capacity,
                weight,
                priority,
                currency,
                description,
                approvalLimit,
                visible,
                fiscalPeriod,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
