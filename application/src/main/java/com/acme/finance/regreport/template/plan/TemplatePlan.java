package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.text.Text;

/** A template plan. Its code is unique within a tenant. */
public final class TemplatePlan {
    private String code;
    private String title;
    private final int quantity;
    private final String invoiceRef;
    private final String country;
    private final String entityCode;
    private final String checksum;
    private TemplatePlanStatus status;

    public TemplatePlan(
            String code,
            String title,
            int quantity,
            String invoiceRef,
            String country,
            String entityCode,
            String checksum,
            TemplatePlanStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.invoiceRef = invoiceRef;
        this.country = country;
        this.entityCode = entityCode;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getCountry() {
        return country;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getChecksum() {
        return checksum;
    }

    public TemplatePlanStatus getStatus() {
        return status;
    }

    public void setStatus(TemplatePlanStatus status) {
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

    public boolean canMoveTo(TemplatePlanStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == TemplatePlanStatus.REJECTED || next == TemplatePlanStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == TemplatePlanStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TemplatePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public TemplatePlan copy() {
        return new TemplatePlan(code, title, quantity, invoiceRef, country, entityCode, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
