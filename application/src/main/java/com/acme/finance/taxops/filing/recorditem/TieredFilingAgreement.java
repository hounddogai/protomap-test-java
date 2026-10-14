package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.text.Text;

/** A tiered filing agreement. Its code is unique within a tenant. */
public final class TieredFilingAgreement {
    private String code;
    private final String name;
    private final String timezone;
    private String invoiceRef;
    private int valueDate;
    private TieredFilingAgreementStatus status;

    public TieredFilingAgreement(
            String code,
            String name,
            String timezone,
            String invoiceRef,
            int valueDate,
            TieredFilingAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.invoiceRef = invoiceRef;
        this.valueDate = valueDate;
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

    public String getTimezone() {
        return timezone;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public TieredFilingAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(TieredFilingAgreementStatus status) {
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

    public boolean canMoveTo(TieredFilingAgreementStatus next) {
        switch (status) {
            case CREATED -> {
                return next == TieredFilingAgreementStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == TieredFilingAgreementStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TieredFilingAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered filing agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tiered filing agreement", code);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public TieredFilingAgreement copy() {
        return new TieredFilingAgreement(code, name, timezone, invoiceRef, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
