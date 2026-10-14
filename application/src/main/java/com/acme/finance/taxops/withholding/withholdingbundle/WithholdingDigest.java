package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.text.Text;

/** The record of a withholding digest and its current status. */
public final class WithholdingDigest {
    private String code;
    private String title;
    private final double floorValue;
    private String invoiceRef;
    private final String entityCode;
    private WithholdingDigestStatus status;

    public WithholdingDigest(
            String code,
            String title,
            double floorValue,
            String invoiceRef,
            String entityCode,
            WithholdingDigestStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.invoiceRef = invoiceRef;
        this.entityCode = entityCode;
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

    public double getFloorValue() {
        return floorValue;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public WithholdingDigestStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingDigestStatus status) {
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

    public boolean canMoveTo(WithholdingDigestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == WithholdingDigestStatus.APPROVED || next == WithholdingDigestStatus.REJECTED;
            }
            case APPROVED -> {
                return next == WithholdingDigestStatus.REJECTED || next == WithholdingDigestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == WithholdingDigestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(WithholdingDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return floorValue;
    }

    public WithholdingDigest copy() {
        return new WithholdingDigest(code, title, floorValue, invoiceRef, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
