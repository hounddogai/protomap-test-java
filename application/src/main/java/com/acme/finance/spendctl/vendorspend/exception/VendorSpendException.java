package com.acme.finance.spendctl.vendorspend.exception;

import com.acme.finance.kit.text.Text;

/** A vendor spend exception as the vendor spend team keeps it. */
public final class VendorSpendException {
    private String code;
    private String name;
    private final double weight;
    private final String notes;
    private String costCenter;
    private final String fiscalPeriod;
    private final int priority;
    private final String summary;
    private final int valueDate;
    private final String externalRef;
    private VendorSpendExceptionStatus status;

    public VendorSpendException(
            String code,
            String name,
            double weight,
            String notes,
            String costCenter,
            String fiscalPeriod,
            int priority,
            String summary,
            int valueDate,
            String externalRef,
            VendorSpendExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.notes = notes;
        this.costCenter = costCenter;
        this.fiscalPeriod = fiscalPeriod;
        this.priority = priority;
        this.summary = summary;
        this.valueDate = valueDate;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getWeight() {
        return weight;
    }

    public String getNotes() {
        return notes;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getPriority() {
        return priority;
    }

    public String getSummary() {
        return summary;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public VendorSpendExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VendorSpendExceptionStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == VendorSpendExceptionStatus.STOPPED;
            }
            case READY -> {
                return next == VendorSpendExceptionStatus.DRAINING;
            }
            case DRAINING -> {
                return next == VendorSpendExceptionStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round(weight * (double) valueDate * 100.0) / 100.0;
    }

    public VendorSpendException copy() {
        return new VendorSpendException(
                code,
                name,
                weight,
                notes,
                costCenter,
                fiscalPeriod,
                priority,
                summary,
                valueDate,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
