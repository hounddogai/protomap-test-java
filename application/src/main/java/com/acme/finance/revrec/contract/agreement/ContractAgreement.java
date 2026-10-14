package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.text.Text;

/** A contract agreement as the contract team keeps it. */
public final class ContractAgreement {
    private final String code;
    private final String name;
    private final String reviewer;
    private final String invoiceRef;
    private final String externalRef;
    private final String segment;
    private final int bookingDate;
    private int expiresAt;
    private ContractAgreementStatus status;

    public ContractAgreement(
            String code,
            String name,
            String reviewer,
            String invoiceRef,
            String externalRef,
            String segment,
            int bookingDate,
            int expiresAt,
            ContractAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.invoiceRef = invoiceRef;
        this.externalRef = externalRef;
        this.segment = segment;
        this.bookingDate = bookingDate;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getSegment() {
        return segment;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public ContractAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ContractAgreementStatus status) {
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

    public boolean canMoveTo(ContractAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ContractAgreementStatus.DRAINING || next == ContractAgreementStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ContractAgreementStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ContractAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedExposure() {
        return Math.round((double) expiresAt * (double) bookingDate * 100.0) / 100.0;
    }

    public ContractAgreement copy() {
        return new ContractAgreement(
                code,
                name,
                reviewer,
                invoiceRef,
                externalRef,
                segment,
                bookingDate,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
