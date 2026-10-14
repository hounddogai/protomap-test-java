package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.text.Text;

/** The record of a tax return agreement and its current status. */
public final class TaxReturnAgreement {
    private final String code;
    private final String name;
    private int endsAt;
    private final String invoiceRef;
    private final String category;
    private final boolean pinned;
    private final String entityCode;
    private final double interestRate;
    private int revision;
    private final double margin;
    private TaxReturnAgreementStatus status;

    public TaxReturnAgreement(
            String code,
            String name,
            int endsAt,
            String invoiceRef,
            String category,
            boolean pinned,
            String entityCode,
            double interestRate,
            int revision,
            double margin,
            TaxReturnAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.invoiceRef = invoiceRef;
        this.category = category;
        this.pinned = pinned;
        this.entityCode = entityCode;
        this.interestRate = interestRate;
        this.revision = revision;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getCategory() {
        return category;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getMargin() {
        return margin;
    }

    public TaxReturnAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnAgreementStatus status) {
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

    public boolean canMoveTo(TaxReturnAgreementStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TaxReturnAgreementStatus.APPROVED || next == TaxReturnAgreementStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == TaxReturnAgreementStatus.REJECTED || next == TaxReturnAgreementStatus.WITHDRAWN;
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

    public void moveTo(TaxReturnAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedTotal() {
        return Math.round((margin - (double) revision) * 100.0) / 100.0;
    }

    public TaxReturnAgreement copy() {
        return new TaxReturnAgreement(
                code,
                name,
                endsAt,
                invoiceRef,
                category,
                pinned,
                entityCode,
                interestRate,
                revision,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
