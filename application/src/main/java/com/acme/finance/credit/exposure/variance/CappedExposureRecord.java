package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.text.Text;

/** A capped exposure record. Its code is unique within a tenant. */
public final class CappedExposureRecord {
    private String code;
    private String name;
    private final double margin;
    private String phone;
    private final String description;
    private double taxRate;
    private final String invoiceRef;
    private CappedExposureRecordStatus status;

    public CappedExposureRecord(
            String code,
            String name,
            double margin,
            String phone,
            String description,
            double taxRate,
            String invoiceRef,
            CappedExposureRecordStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.phone = phone;
        this.description = description;
        this.taxRate = taxRate;
        this.invoiceRef = invoiceRef;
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

    public double getMargin() {
        return margin;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDescription() {
        return description;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public CappedExposureRecordStatus getStatus() {
        return status;
    }

    public void setStatus(CappedExposureRecordStatus status) {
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

    public boolean canMoveTo(CappedExposureRecordStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == CappedExposureRecordStatus.ARCHIVED;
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
                return next == CappedExposureRecordStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CappedExposureRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped exposure record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped exposure record", code);
    }

    public double weightedVolume() {
        return Math.round((taxRate - margin) * 100.0) / 100.0;
    }

    public CappedExposureRecord copy() {
        return new CappedExposureRecord(code, name, margin, phone, description, taxRate, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
