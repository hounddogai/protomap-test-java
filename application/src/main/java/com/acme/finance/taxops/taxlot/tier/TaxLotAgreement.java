package com.acme.finance.taxops.taxlot.tier;

import com.acme.finance.kit.text.Text;

/** A tax lot agreement as the tax lot team keeps it. */
public final class TaxLotAgreement {
    private final String code;
    private String label;
    private int revision;
    private int startsAt;
    private String invoiceRef;
    private String reviewer;
    private TaxLotAgreementStatus status;

    public TaxLotAgreement(
            String code,
            String label,
            int revision,
            int startsAt,
            String invoiceRef,
            String reviewer,
            TaxLotAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.startsAt = startsAt;
        this.invoiceRef = invoiceRef;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public TaxLotAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotAgreementStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == TaxLotAgreementStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "tax lot agreement", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) revision - (double) startsAt) * 100.0) / 100.0;
    }

    public TaxLotAgreement copy() {
        return new TaxLotAgreement(code, label, revision, startsAt, invoiceRef, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
