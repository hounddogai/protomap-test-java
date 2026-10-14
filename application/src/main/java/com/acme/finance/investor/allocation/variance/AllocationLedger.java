package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.text.Text;

/** A allocation ledger. Its code is unique within a tenant. */
public final class AllocationLedger {
    private String code;
    private final String name;
    private String phone;
    private final double exposure;
    private String ledgerCode;
    private final String summary;
    private int revision;
    private final String invoiceRef;
    private final String reviewer;
    private int retries;
    private AllocationLedgerStatus status;

    public AllocationLedger(
            String code,
            String name,
            String phone,
            double exposure,
            String ledgerCode,
            String summary,
            int revision,
            String invoiceRef,
            String reviewer,
            int retries,
            AllocationLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.exposure = exposure;
        this.ledgerCode = ledgerCode;
        this.summary = summary;
        this.revision = revision;
        this.invoiceRef = invoiceRef;
        this.reviewer = reviewer;
        this.retries = retries;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getExposure() {
        return exposure;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getSummary() {
        return summary;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public AllocationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationLedgerStatus status) {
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

    public boolean canMoveTo(AllocationLedgerStatus next) {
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
                return next == AllocationLedgerStatus.REJECTED || next == AllocationLedgerStatus.WITHDRAWN;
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

    public void moveTo(AllocationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedVolume() {
        return Math.round(exposure * (double) revision * 100.0) / 100.0;
    }

    public AllocationLedger copy() {
        return new AllocationLedger(
                code,
                name,
                phone,
                exposure,
                ledgerCode,
                summary,
                revision,
                invoiceRef,
                reviewer,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
