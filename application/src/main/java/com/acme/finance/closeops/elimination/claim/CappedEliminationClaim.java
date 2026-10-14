package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.text.Text;

/** The record of a capped elimination claim and its current status. */
public final class CappedEliminationClaim {
    private final String code;
    private final String title;
    private final boolean archived;
    private final String externalRef;
    private int revision;
    private final String contactEmail;
    private final String invoiceRef;
    private final String reviewer;
    private CappedEliminationClaimStatus status;

    public CappedEliminationClaim(
            String code,
            String title,
            boolean archived,
            String externalRef,
            int revision,
            String contactEmail,
            String invoiceRef,
            String reviewer,
            CappedEliminationClaimStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.externalRef = externalRef;
        this.revision = revision;
        this.contactEmail = contactEmail;
        this.invoiceRef = invoiceRef;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public CappedEliminationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(CappedEliminationClaimStatus status) {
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

    public boolean canMoveTo(CappedEliminationClaimStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedEliminationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped elimination claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return (double) revision;
    }

    public CappedEliminationClaim copy() {
        return new CappedEliminationClaim(
                code,
                title,
                archived,
                externalRef,
                revision,
                contactEmail,
                invoiceRef,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
